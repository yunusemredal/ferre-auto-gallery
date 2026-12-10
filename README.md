# 🚗 Ferre Auto Gallery

**English** | [Türkçe](#türkçe)

[![Java 11+](https://img.shields.io/badge/Java-11%2B-ed8b00.svg)](https://adoptium.net/)
[![Swing](https://img.shields.io/badge/GUI-Swing-5382a1.svg)](https://docs.oracle.com/javase/tutorial/uiswing/)
[![SQLite](https://img.shields.io/badge/DB-SQLite-003b57.svg)](https://www.sqlite.org/)
[![Tests](https://img.shields.io/badge/tests-41%20passing-brightgreen.svg)](src/test/java/CarCode/DatabaseTest.java)
[![License: MIT](https://img.shields.io/badge/License-MIT-lightgrey.svg)](LICENSE)

> 🎯 **What it is:** a desktop app for a small used-car dealership: car inventory, customers, sales and staff accounts.  
> 🗓️ **Origin:** a Java course project from 2022 (Swing screens built in a GUI designer), revisited in 2026 so that it builds and runs end to end.  
> 🧰 **Stack:** Java 11+, Swing, SQLite over JDBC; no server needed. The project also had a web part backed by PostgreSQL; that part is not in this repository.

## ✨ What it does

| Screen | Who | What |
|---|---|---|
| Home | everyone | open staff login or add a customer |
| Staff login | staff, admins | opens car registration and car search; admins also get the admin panel |
| Car registration | staff | add a car (brand, model, year, fuel, gearbox, km, body, power, engine size, drive, colour, warranty, plate), delete a car, see the full list |
| Car search | staff | filter by brand, model, year, fuel, gearbox, body, power and colour; sell a car to a customer |
| Customer registration | everyone | add a customer; the new customer id is shown, because a sale needs it |
| Admin panel | admins | list staff, add staff, remove staff, grant or remove admin rights |

## 🚀 Running it

You need a JDK 11 or newer (`java` and `javac` on the PATH). The build script downloads three small libraries from Maven Central into `lib/` (swing-layout, sqlite-jdbc, slf4j), compiles, runs the tests and builds a jar.

```powershell
# Windows
.\build.ps1
java -jar build\ferre-auto-gallery.jar
```

```bash
# Linux / macOS / Git Bash
./build.sh
java -jar build/ferre-auto-gallery.jar
```

On first start the app creates `data/ferre-auto-gallery.db` next to where it runs, with one account:

| User | Password | Role |
|---|---|---|
| `admin` | `admin` | admin |

**Change this right away:** log in, add your own staff account in the admin panel, give it admin rights, then remove the default `admin`. The panel does not let you remove or demote the last admin, so you cannot lock yourself out.

Use another database file with `java -Dferre.db=path/to/file.db -jar build/ferre-auto-gallery.jar`.

## 🏗️ How it is built

```mermaid
flowchart LR
    A["Swing screens<br/>homePage, userLogin, CarsFrame, ..."] --> B["databaseProcesses<br/>all SQL in one class"]
    B --> C["SQLite file<br/>schema.sql on first start"]
```

- **One data class:** every screen goes through `databaseProcesses`. Every value is a query parameter; table and column names that come from screens are checked against a fixed list.
- **Passwords:** stored as salted PBKDF2-SHA256 hashes (120,000 iterations), never as plain text, and never shown on screen.
- **Sales:** marking the car sold and linking it to the customer happen in one transaction; an unknown car, an unknown customer or an already sold car is reported, and nothing changes.
- **Schema:** [src/main/resources/schema.sql](src/main/resources/schema.sql), three tables: `Araba` (cars), `Musteriler` (customers), `Hesap_tipi` (staff accounts).

```
src/main/java/CarCode/   screens + databaseProcesses + model classes (Cars, Customer, accountType)
src/main/resources/      schema.sql, logo and icons
src/test/java/CarCode/   DatabaseTest: 41 checks, run by the build scripts
```

## 🧪 Tests

`DatabaseTest` runs on a fresh database file per test and checks, among others: the default admin on first start; login for admins, staff, wrong passwords and SQL-injection attempts; hashed passwords; adding, filtering and deleting cars; duplicate plates; the sale flow and its error cases; and that only allowed fields can be updated. The build scripts stop if a check fails.

## ⚠️ Limitations

- **Screens are as designed in 2022:** fixed-size Swing windows built in a GUI designer, labels in Turkish.
- **No price or model series:** the database has no such fields, so they are not part of the forms.
- **Local, single-user use:** one SQLite file, no network, no user audit trail.

## 📄 License

MIT, see [LICENSE](LICENSE).

---

<a name="türkçe"></a>

# 🚗 Ferre Auto Gallery

[English](#-ferre-auto-gallery) | **Türkçe**

> 🎯 **Nedir:** küçük bir ikinci el araç galerisi için masaüstü uygulaması: araç envanteri, müşteriler, satış ve personel hesapları.  
> 🗓️ **Geçmişi:** 2022'de yazılmış bir Java ders projesi (Swing ekranları görsel tasarım aracıyla), 2026'da baştan sona derlenip çalışacak hâle getirildi.  
> 🧰 **Teknolojiler:** Java 11+, Swing, JDBC üzerinden SQLite; sunucu gerekmez. Projenin PostgreSQL kullanan bir web ayağı da vardı; o bölüm bu repoda yer almıyor.

## ✨ Neler yapıyor

| Ekran | Kim | Ne |
|---|---|---|
| Ana sayfa | herkes | personel girişi ya da müşteri ekleme |
| Personel girişi | personel, yönetici | araç kayıt ve araç arama ekranlarını açar; yöneticiye ayrıca yönetici paneli açılır |
| Araç kayıt | personel | araç ekleme (marka, model, yıl, yakıt, vites, km, kasa, güç, motor hacmi, çekiş, renk, garanti, plaka), araç silme, tüm liste |
| Araç arama | personel | marka, model, yıl, yakıt, vites, kasa, güç ve renge göre süzme; aracı müşteriye satma |
| Müşteri kayıt | herkes | müşteri ekleme; satışta gerektiği için yeni müşterinin id'si gösterilir |
| Yönetici paneli | yönetici | personeli listeleme, ekleme, çıkarma, yöneticilik verme ya da alma |

## 🚀 Çalıştırma

JDK 11 ya da üstü gerekir (`java` ve `javac` PATH'te olmalı). Derleme betiği üç küçük kütüphaneyi (swing-layout, sqlite-jdbc, slf4j) Maven Central'dan `lib/` klasörüne indirir, derler, testleri çalıştırır ve jar dosyasını üretir.

```powershell
# Windows
.\build.ps1
java -jar build\ferre-auto-gallery.jar
```

```bash
# Linux / macOS / Git Bash
./build.sh
java -jar build/ferre-auto-gallery.jar
```

İlk açılışta uygulama, çalıştığı klasörde `data/ferre-auto-gallery.db` dosyasını tek bir hesapla oluşturur:

| Kullanıcı | Şifre | Rol |
|---|---|---|
| `admin` | `admin` | yönetici |

**Bunu hemen değiştirin:** giriş yapın, yönetici panelinden kendi personel hesabınızı ekleyin, ona yöneticilik verin, sonra varsayılan `admin` hesabını silin. Panel son yöneticinin silinmesine ya da yetkisinin alınmasına izin vermez; kendinizi dışarıda bırakamazsınız.

Başka bir veritabanı dosyası için: `java -Dferre.db=yol/dosya.db -jar build/ferre-auto-gallery.jar`.

## 🏗️ Yapı

- **Tek veri sınıfı:** bütün ekranlar `databaseProcesses` üzerinden çalışır. Her değer sorgu parametresidir; ekranlardan gelen tablo ve sütun adları sabit bir listeyle denetlenir.
- **Şifreler:** tuzlu PBKDF2-SHA256 özeti olarak saklanır (120.000 tekrar); düz metin olarak tutulmaz, ekranda gösterilmez.
- **Satış:** aracın satıldı olarak işaretlenmesi ve müşteriye bağlanması tek bir işlemde (transaction) yapılır. Olmayan araç, olmayan müşteri ya da zaten satılmış araç bildirilir ve hiçbir şey değişmez.
- **Şema:** [src/main/resources/schema.sql](src/main/resources/schema.sql); üç tablo: `Araba`, `Musteriler`, `Hesap_tipi`.

## 🧪 Testler

`DatabaseTest` her test için yeni bir veritabanı dosyasıyla çalışır ve şunları denetler: ilk açılışta varsayılan yönetici; yönetici, personel, yanlış şifre ve SQL enjeksiyonu denemeleriyle giriş; şifrelerin özet olarak saklanması; araç ekleme, süzme ve silme; aynı plakanın reddedilmesi; satış akışı ve hata durumları; yalnızca izin verilen alanların güncellenebilmesi. Bir kontrol başarısız olursa derleme betikleri durur.

## ⚠️ Sınırlılıklar

- **Ekranlar 2022 tasarımıyla:** görsel tasarım aracıyla yapılmış sabit boyutlu Swing pencereleri, Türkçe etiketler.
- **Fiyat ve seri yok:** veritabanında bu alanlar olmadığı için formlarda da yer almıyor.
- **Yerel, tek kullanıcılı:** tek SQLite dosyası, ağ yok, kullanıcı işlem kaydı yok.

## 📄 Lisans

MIT, bkz. [LICENSE](LICENSE).
