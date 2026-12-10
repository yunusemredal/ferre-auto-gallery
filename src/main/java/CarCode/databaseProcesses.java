package CarCode;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.sql.*;
import java.util.*;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * SQLite data access for the gallery. The database file is created on first use
 * (default: data/ferre-auto-gallery.db, override with -Dferre.db=path) from
 * schema.sql, with one default administrator account (admin / admin).
 * Every query takes its values as parameters; table and column names that come
 * from the screens are checked against a fixed list.
 */
public class databaseProcesses {

    static final int LOGIN_STAFF = 0, LOGIN_ADMIN = 1, LOGIN_FAILED = 2;
    static final int SALE_OK = 0, SALE_ALREADY_SOLD = 1, SALE_NO_CAR = 2, SALE_NO_CUSTOMER = 3;

    private static final Map<String, Set<String>> UPDATABLE = new HashMap<>();
    static {
        UPDATABLE.put("Araba", new HashSet<>(Arrays.asList("Durum")));
        UPDATABLE.put("Musteriler", new HashSet<>(Arrays.asList("araba_id")));
        UPDATABLE.put("Hesap_tipi", new HashSet<>(Arrays.asList("admin_tip")));
    }
    /** Columns a car search may filter on. */
    static final Set<String> SEARCHABLE = new HashSet<>(Arrays.asList(
            "Marka", "Model", "Yil", "Yakit", "Vites", "Kasa", "Motor_Gucu", "Renk"));

    private static volatile boolean schemaReady = false;

    static String databasePath() {
        return System.getProperty("ferre.db", "data/ferre-auto-gallery.db");
    }

    public Connection Baglan() throws SQLException {
        Path path = Paths.get(databasePath()).toAbsolutePath();
        try {
            if (path.getParent() != null) Files.createDirectories(path.getParent());
        } catch (IOException e) {
            throw new SQLException("Veritabanı klasörü oluşturulamadı: " + path.getParent(), e);
        }
        Connection connection = DriverManager.getConnection("jdbc:sqlite:" + path);
        try (Statement st = connection.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON");
        }
        if (!schemaReady) {
            synchronized (databaseProcesses.class) {
                if (!schemaReady) {
                    createSchema(connection);
                    schemaReady = true;
                }
            }
        }
        return connection;
    }

    static void resetForTests() {
        schemaReady = false;
    }

    private void createSchema(Connection connection) throws SQLException {
        String sql;
        try (InputStream in = databaseProcesses.class.getResourceAsStream("/schema.sql")) {
            if (in == null) throw new SQLException("schema.sql bulunamadı");
            sql = new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new SQLException("schema.sql okunamadı", e);
        }
        try (Statement st = connection.createStatement()) {
            for (String part : sql.replaceAll("(?m)^--.*$", "").split(";")) {
                if (!part.trim().isEmpty()) st.execute(part);
            }
        }
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM Hesap_tipi")) {
            if (rs.next() && rs.getInt(1) == 0) {
                try (PreparedStatement ps = connection.prepareStatement(
                        "INSERT INTO Hesap_tipi(id, employeName, employePassword, admin_tip) VALUES (1, 'admin', ?, '1')")) {
                    ps.setString(1, hashPassword("admin"));
                    ps.executeUpdate();
                }
            }
        }
    }

    // ------------------------------------------------------------------ passwords
    static String hashPassword(String password) {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        return "pbkdf2$120000$" + Base64.getEncoder().encodeToString(salt) + "$"
                + Base64.getEncoder().encodeToString(pbkdf2(password, salt, 120000));
    }

    static boolean checkPassword(String password, String stored) {
        if (password == null || stored == null) return false;
        String[] p = stored.split("\\$");
        if (p.length != 4 || !p[0].equals("pbkdf2")) return false;
        byte[] expected = Base64.getDecoder().decode(p[3]);
        byte[] actual = pbkdf2(password, Base64.getDecoder().decode(p[2]), Integer.parseInt(p[1]));
        return java.security.MessageDigest.isEqual(expected, actual);
    }

    private static byte[] pbkdf2(String password, byte[] salt, int iterations) {
        try {
            KeySpec spec = new PBEKeySpec(password.toCharArray(), salt, iterations, 256);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    // ------------------------------------------------------------------ cars
    // marka, model, yıl, yakıt, vites, km, kasa, motor gücü, motor hacmi, çekiş, renk, garanti, plaka
    public int CarAdd(String Marka, String Model, int Yıl, String Yakıt, String Vites, int KM, String Kasa,
                      int Motor_Gucu, int Motor_Hacmi, String Cekis, String Renk, int Garanti, String Plaka) {
        String sql = "INSERT INTO Araba(Marka, Model, Yil, Yakit, Vites, KM, Kasa, Motor_Gucu, Motor_Hacmi, Cekis, Renk, Garanti, Plaka) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection connection = Baglan(); PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, Marka);
            ps.setString(2, Model);
            ps.setInt(3, Yıl);
            ps.setString(4, Yakıt);
            ps.setString(5, Vites);
            ps.setInt(6, KM);
            ps.setString(7, Kasa);
            ps.setInt(8, Motor_Gucu);
            ps.setInt(9, Motor_Hacmi);
            ps.setString(10, Cekis);
            ps.setString(11, Renk);
            ps.setInt(12, Garanti);
            ps.setString(13, Plaka);
            ps.executeUpdate();
            return 0;
        } catch (SQLException e) {
            System.out.println("İşlem yapılamadı: " + e.getMessage());
            return 1;
        }
    }

    private static Cars readCar(ResultSet rs) throws SQLException {
        Cars car = new Cars();
        car.setAraba_id(rs.getString("id"));
        car.setMarka(rs.getString("Marka"));
        car.setModel(rs.getString("Model"));
        car.setYıl(rs.getInt("Yil"));
        car.setYakıt(rs.getString("Yakit"));
        car.setVites(rs.getString("Vites"));
        car.setKM(rs.getInt("KM"));
        car.setKasa(rs.getString("Kasa"));
        car.setMotorGucu(rs.getInt("Motor_Gucu"));
        car.setMotorHacmi(rs.getInt("Motor_Hacmi"));
        car.setCekis(rs.getString("Cekis"));
        car.setRenk(rs.getString("Renk"));
        car.setGaranti(rs.getInt("Garanti"));
        car.setPlaka(rs.getString("Plaka"));
        car.setDurum(rs.getString("Durum"));
        return car;
    }

    public Cars SearchData(int id) {
        try (Connection connection = Baglan();
             PreparedStatement ps = connection.prepareStatement("SELECT * FROM Araba WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? readCar(rs) : null;
            }
        } catch (SQLException e) {
            System.out.println("İşlem yapılamadı: " + e.getMessage());
            return null;
        }
    }

    public ArrayList<Cars> fetchCars() {
        return searchCars(Collections.emptyMap());
    }

    /** Cars matching every given column = value filter (columns from SEARCHABLE). */
    public ArrayList<Cars> searchCars(Map<String, String> filters) {
        StringBuilder sql = new StringBuilder("SELECT * FROM Araba");
        List<String> values = new ArrayList<>();
        for (Map.Entry<String, String> f : filters.entrySet()) {
            if (!SEARCHABLE.contains(f.getKey())) throw new IllegalArgumentException("Aranamayan sütun: " + f.getKey());
            sql.append(values.isEmpty() ? " WHERE " : " AND ").append(f.getKey()).append(" = ?");
            values.add(f.getValue());
        }
        sql.append(" ORDER BY id");
        ArrayList<Cars> cars = new ArrayList<>();
        try (Connection connection = Baglan(); PreparedStatement ps = connection.prepareStatement(sql.toString())) {
            for (int i = 0; i < values.size(); i++) ps.setString(i + 1, values.get(i));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) cars.add(readCar(rs));
            }
        } catch (SQLException e) {
            System.out.println("İşlem yapılamadı: " + e.getMessage());
        }
        return cars;
    }

    /** Sells a car to a customer in one transaction. */
    public int sellCar(int customerId, int carId) {
        try (Connection connection = Baglan()) {
            connection.setAutoCommit(false);
            try {
                String state;
                try (PreparedStatement ps = connection.prepareStatement("SELECT Durum FROM Araba WHERE id = ?")) {
                    ps.setInt(1, carId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            connection.rollback();
                            return SALE_NO_CAR;
                        }
                        state = rs.getString(1);
                    }
                }
                if ("SATILDI".equals(state)) {
                    connection.rollback();
                    return SALE_ALREADY_SOLD;
                }
                try (PreparedStatement ps = connection.prepareStatement("UPDATE Musteriler SET araba_id = ? WHERE id = ?")) {
                    ps.setInt(1, carId);
                    ps.setInt(2, customerId);
                    if (ps.executeUpdate() == 0) {
                        connection.rollback();
                        return SALE_NO_CUSTOMER;
                    }
                }
                try (PreparedStatement ps = connection.prepareStatement("UPDATE Araba SET Durum = 'SATILDI' WHERE id = ?")) {
                    ps.setInt(1, carId);
                    ps.executeUpdate();
                }
                connection.commit();
                return SALE_OK;
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        } catch (SQLException e) {
            System.out.println("İşlem yapılamadı: " + e.getMessage());
            return SALE_NO_CAR;
        }
    }

    // ------------------------------------------------------------------ customers
    public ArrayList<Customer> customers() {
        ArrayList<Customer> list = new ArrayList<>();
        try (Connection connection = Baglan(); Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM Musteriler ORDER BY id")) {
            while (rs.next()) list.add(readCustomer(rs));
        } catch (SQLException e) {
            System.out.println("Hata ile karşılaşıldı: " + e.getMessage());
        }
        return list;
    }

    private static Customer readCustomer(ResultSet rs) throws SQLException {
        Customer c = new Customer();
        c.setCustomerId(rs.getInt("id"));
        c.setCustomerName(rs.getString("customerName"));
        c.setCustomerSurname(rs.getString("customerSurname"));
        c.setCustomerPhone(rs.getString("customerPhone"));
        c.setAraba_id(rs.getString("araba_id"));
        return c;
    }

    /** Adds a customer; returns the new customer's id, or -1 on failure. */
    public int CustomerAdd(String customerName, String customerSurname, String customerPhone) {
        if (customerName == null || customerName.trim().isEmpty()) return -1;
        String sql = "INSERT INTO Musteriler(customerName, customerSurname, customerPhone) VALUES (?,?,?)";
        try (Connection connection = Baglan();
             PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, customerName.trim());
            ps.setString(2, customerSurname);
            ps.setString(3, customerPhone);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                return keys.next() ? keys.getInt(1) : -1;
            }
        } catch (SQLException e) {
            System.out.println("Hata, lütfen girdiğiniz bilgileri kontrol ediniz: " + e.getMessage());
            return -1;
        }
    }

    public Customer VerileriGetirMusteri(int id) {
        try (Connection connection = Baglan();
             PreparedStatement ps = connection.prepareStatement("SELECT * FROM Musteriler WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? readCustomer(rs) : null;
            }
        } catch (SQLException e) {
            System.out.println("İşlem yapılamadı: " + e.getMessage());
            return null;
        }
    }

    // ------------------------------------------------------------------ staff accounts
    public int addingAccountType(int id, String employeName, int AdminId, String employePassword) {
        if (employeName == null || employeName.trim().isEmpty() || employePassword == null || employePassword.isEmpty()) {
            return 1;
        }
        String sql = "INSERT INTO Hesap_tipi(id, employeName, AdminId, employePassword) VALUES (?,?,?,?)";
        try (Connection connection = Baglan(); PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, employeName.trim());
            ps.setInt(3, AdminId);
            ps.setString(4, hashPassword(employePassword));
            ps.executeUpdate();
            return 0;
        } catch (SQLException e) {
            System.out.println("İşlem başarısız: " + e.getMessage());
            return 1;
        }
    }

    private static accountType readAccount(ResultSet rs) throws SQLException {
        accountType a = new accountType();
        a.setId(rs.getInt("id"));
        a.setEmployeName(rs.getString("employeName"));
        a.setEmployeSurname(rs.getString("employeSurname"));
        a.setAdminid(rs.getInt("AdminId"));
        a.setAdminName(rs.getString("adminName"));
        a.isAdmin = "1".equals(rs.getString("admin_tip"));
        return a;
    }

    public accountType searchAccountType(int id) {
        try (Connection connection = Baglan();
             PreparedStatement ps = connection.prepareStatement("SELECT * FROM Hesap_tipi WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? readAccount(rs) : null;
            }
        } catch (SQLException e) {
            System.out.println("İşlem başarısız: " + e.getMessage());
            return null;
        }
    }

    /** LOGIN_ADMIN, LOGIN_STAFF or LOGIN_FAILED. */
    public int singIn(String name, String password) {
        try (Connection connection = Baglan();
             PreparedStatement ps = connection.prepareStatement(
                     "SELECT employePassword, admin_tip FROM Hesap_tipi WHERE employeName = ?")) {
            ps.setString(1, name == null ? "" : name.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next() && checkPassword(password, rs.getString("employePassword"))) {
                    return "1".equals(rs.getString("admin_tip")) ? LOGIN_ADMIN : LOGIN_STAFF;
                }
                return LOGIN_FAILED;
            }
        } catch (SQLException e) {
            System.out.println("Giriş yapılamadı: " + e.getMessage());
            return LOGIN_FAILED;
        }
    }

    public ArrayList<accountType> dataaccountTypes() {
        ArrayList<accountType> list = new ArrayList<>();
        try (Connection connection = Baglan(); Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM Hesap_tipi ORDER BY id")) {
            while (rs.next()) list.add(readAccount(rs));
        } catch (SQLException e) {
            System.out.println("İşlem başarısız: " + e.getMessage());
        }
        return list;
    }

    // ------------------------------------------------------------------ generic update / delete
    /** Returns the number of changed rows. Table and column must be in the allowed list. */
    public int updates(String tabloIsmı, String guncellenicekSütunIsmi, int Id, String newValue) {
        Set<String> columns = UPDATABLE.get(tabloIsmı);
        if (columns == null || !columns.contains(guncellenicekSütunIsmi)) {
            throw new IllegalArgumentException("Güncellenemeyen alan: " + tabloIsmı + "." + guncellenicekSütunIsmi);
        }
        if ("admin_tip".equals(guncellenicekSütunIsmi) && !"0".equals(newValue) && !"1".equals(newValue)) {
            throw new IllegalArgumentException("Yetki 0 (personel) ya da 1 (yönetici) olmalı");
        }
        String sql = "UPDATE " + tabloIsmı + " SET " + guncellenicekSütunIsmi + " = ? WHERE id = ?";
        try (Connection connection = Baglan(); PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, newValue);
            ps.setInt(2, Id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("İşlem yapılamadı: " + e.getMessage());
            return 0;
        }
    }

    /** Returns the number of deleted rows. */
    public int delete(String tabloIsmı, int Id) {
        if (!UPDATABLE.containsKey(tabloIsmı)) throw new IllegalArgumentException("Silinemeyen tablo: " + tabloIsmı);
        try (Connection connection = Baglan();
             PreparedStatement ps = connection.prepareStatement("DELETE FROM " + tabloIsmı + " WHERE id = ?")) {
            ps.setInt(1, Id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("İşlem yapılamadı: " + e.getMessage());
            return 0;
        }
    }
}
