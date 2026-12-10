package CarCode;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Database tests without a test framework: run with scripts/build (exit code 1 on failure).
 * Each test gets a fresh SQLite file.
 */
public class DatabaseTest {
    private static int failed = 0, passed = 0;

    private static void check(boolean ok, String what) {
        if (ok) passed++;
        else { failed++; System.out.println("FAIL: " + what); }
    }

    private static databaseProcesses freshDb() throws Exception {
        Path dir = Files.createTempDirectory("ferre-test");
        System.setProperty("ferre.db", dir.resolve("test.db").toString());
        databaseProcesses.resetForTests();
        return new databaseProcesses();
    }

    public static void main(String[] args) throws Exception {
        firstStartCreatesSchemaAndDefaultAdmin();
        loginChecksPasswordsAndRoles();
        loginIsNotOpenToSqlInjection();
        passwordsAreNotStoredInPlainText();
        carsCanBeAddedSearchedAndDeleted();
        searchRejectsUnknownColumns();
        saleFlowAndItsErrors();
        customersAreListed();
        updatesOnlyAllowedFields();
        System.out.println(passed + " passed, " + failed + " failed");
        if (failed > 0) System.exit(1);
    }

    static void firstStartCreatesSchemaAndDefaultAdmin() throws Exception {
        databaseProcesses db = freshDb();
        List<accountType> accounts = db.dataaccountTypes();
        check(accounts.size() == 1 && accounts.get(0).employeName.equals("admin") && accounts.get(0).isAdmin,
                "a new database has exactly one admin account");
        check(db.fetchCars().isEmpty(), "a new database has no cars");
    }

    static void loginChecksPasswordsAndRoles() throws Exception {
        databaseProcesses db = freshDb();
        check(db.singIn("admin", "admin") == databaseProcesses.LOGIN_ADMIN, "default admin logs in as admin");
        check(db.addingAccountType(2, "ayse", 1, "gizli") == 0, "staff account is added");
        check(db.singIn("ayse", "gizli") == databaseProcesses.LOGIN_STAFF, "staff logs in as staff");
        check(db.singIn("ayse", "yanlis") == databaseProcesses.LOGIN_FAILED, "wrong password is rejected");
        check(db.singIn("yok", "gizli") == databaseProcesses.LOGIN_FAILED, "unknown user is rejected");
        check(db.addingAccountType(3, "ayse", 1, "x") == 1, "duplicate user name is rejected");
        check(db.addingAccountType(2, "mehmet", 1, "x") == 1, "duplicate id is rejected");
        check(db.addingAccountType(4, "  ", 1, "x") == 1, "empty name is rejected");
        check(db.addingAccountType(5, "ali", 1, "") == 1, "empty password is rejected");
    }

    static void loginIsNotOpenToSqlInjection() throws Exception {
        databaseProcesses db = freshDb();
        check(db.singIn("admin' --", "x") == databaseProcesses.LOGIN_FAILED, "comment injection does not log in");
        check(db.singIn("' OR '1'='1", "' OR '1'='1") == databaseProcesses.LOGIN_FAILED, "OR injection does not log in");
    }

    static void passwordsAreNotStoredInPlainText() throws Exception {
        databaseProcesses db = freshDb();
        db.addingAccountType(2, "ayse", 1, "gizli");
        try (java.sql.Connection c = db.Baglan(); java.sql.Statement st = c.createStatement();
             java.sql.ResultSet rs = st.executeQuery("SELECT employePassword FROM Hesap_tipi WHERE id = 2")) {
            rs.next();
            String stored = rs.getString(1);
            check(stored.startsWith("pbkdf2$") && !stored.contains("gizli"), "password is stored as a salted hash");
        }
    }

    static void carsCanBeAddedSearchedAndDeleted() throws Exception {
        databaseProcesses db = freshDb();
        check(db.CarAdd("Renault", "Clio", 2019, "Benzin", "Manuel", 45000, "Hatchback", 90, 999, "Önden", "Beyaz", 1, "41 ABC 123") == 0, "car 1 added");
        check(db.CarAdd("Fiat", "Egea", 2021, "Dizel", "Otomatik", 20000, "Sedan", 120, 1598, "Önden", "Gri", 2, "41 XYZ 9") == 0, "car 2 added");
        check(db.CarAdd("Fiat", "Doblo", 2018, "Dizel", "Manuel", 90000, "MPV", 95, 1248, "Önden", "Beyaz", 0, "41 XYZ 9") == 1, "duplicate plate is rejected");
        check(db.CarAdd("Fiat", "Doblo", 2018, "Dizel", "Manuel", 90000, "MPV", 95, 1248, "Önden", "Beyaz", 0, null) == 0, "car without a plate is added");
        check(db.fetchCars().size() == 3, "three cars listed (all rows, not only the last)");
        Map<String, String> f = new LinkedHashMap<>();
        f.put("Marka", "Fiat");
        check(db.searchCars(f).size() == 2, "brand filter");
        f.put("Renk", "Beyaz");
        check(db.searchCars(f).size() == 1 && db.searchCars(f).get(0).Model.equals("Doblo"), "two filters are combined with AND");
        f.put("Marka", "x' OR '1'='1");
        check(db.searchCars(f).isEmpty(), "filter values are parameters, not SQL");
        Cars clio = db.SearchData(1);
        check(clio != null && clio.Yıl == 2019 && clio.Durum.equals("SATILIK") && clio.Cekis.equals("Önden"), "car read back with Turkish text and default state");
        check(db.delete("Araba", 1) == 1 && db.SearchData(1) == null, "car deleted");
        check(db.delete("Araba", 99) == 0, "deleting a missing car reports 0 rows");
    }

    static void searchRejectsUnknownColumns() throws Exception {
        databaseProcesses db = freshDb();
        Map<String, String> f = new HashMap<>();
        f.put("1=1; DROP TABLE Araba; --", "x");
        boolean threw = false;
        try { db.searchCars(f); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "search on an unknown column is refused");
    }

    static void saleFlowAndItsErrors() throws Exception {
        databaseProcesses db = freshDb();
        db.CarAdd("Renault", "Clio", 2019, "Benzin", "Manuel", 45000, "Hatchback", 90, 999, "Önden", "Beyaz", 1, "41 ABC 123");
        int customer = db.CustomerAdd("Ali", "Yılmaz", "0000");
        check(customer > 0, "customer added with a new id");
        check(db.sellCar(customer, 99) == databaseProcesses.SALE_NO_CAR, "unknown car");
        check(db.sellCar(999, 1) == databaseProcesses.SALE_NO_CUSTOMER, "unknown customer");
        check(db.SearchData(1).Durum.equals("SATILIK"), "a failed sale leaves the car for sale");
        check(db.sellCar(customer, 1) == databaseProcesses.SALE_OK, "sale succeeds");
        check(db.SearchData(1).Durum.equals("SATILDI"), "car marked sold");
        check("1".equals(db.VerileriGetirMusteri(customer).araba_id), "customer linked to the car");
        check(db.sellCar(customer, 1) == databaseProcesses.SALE_ALREADY_SOLD, "a sold car cannot be sold again");
    }

    static void customersAreListed() throws Exception {
        databaseProcesses db = freshDb();
        db.CustomerAdd("Ali", "Yılmaz", "1");
        db.CustomerAdd("Ayşe", "Demir", "2");
        check(db.CustomerAdd(" ", "x", "3") == -1, "empty customer name is rejected");
        List<Customer> all = db.customers();
        check(all.size() == 2 && all.get(1).customerName.equals("Ayşe"), "all customers listed");
    }

    static void updatesOnlyAllowedFields() throws Exception {
        databaseProcesses db = freshDb();
        db.addingAccountType(2, "ayse", 1, "gizli");
        check(db.updates("Hesap_tipi", "admin_tip", 2, "1") == 1, "authority updated");
        check(db.singIn("ayse", "gizli") == databaseProcesses.LOGIN_ADMIN, "promoted user logs in as admin");
        boolean threw = false;
        try { db.updates("Hesap_tipi", "employePassword", 2, "x"); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "password column cannot be changed through updates()");
        threw = false;
        try { db.updates("Hesap_tipi", "admin_tip", 2, "9"); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "authority must be 0 or 1");
        threw = false;
        try { db.delete("sqlite_master", 1); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "delete refuses unknown tables");
    }
}
