-- Ferre Auto Gallery: SQLite schema, created on first start (see databaseProcesses.Baglan)

CREATE TABLE IF NOT EXISTS Araba (
    id          INTEGER PRIMARY KEY AUTOINCREMENT,
    Marka       TEXT    NOT NULL,
    Model       TEXT,
    Yil         INTEGER,
    Yakit       TEXT,
    Vites       TEXT,
    KM          INTEGER,
    Kasa        TEXT,
    Motor_Gucu  INTEGER,
    Motor_Hacmi INTEGER,
    Cekis       TEXT,
    Renk        TEXT,
    Garanti     INTEGER,
    Plaka       TEXT    UNIQUE,
    Durum       TEXT    NOT NULL DEFAULT 'SATILIK'
);

CREATE TABLE IF NOT EXISTS Musteriler (
    id              INTEGER PRIMARY KEY AUTOINCREMENT,
    customerName    TEXT NOT NULL,
    customerSurname TEXT,
    customerPhone   TEXT,
    araba_id        INTEGER REFERENCES Araba(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS Hesap_tipi (
    id              INTEGER PRIMARY KEY,
    employeName     TEXT NOT NULL UNIQUE,
    employeSurname  TEXT,
    employePassword TEXT NOT NULL,
    adminName       TEXT,
    AdminId         INTEGER,
    admin_tip       TEXT NOT NULL DEFAULT '0' CHECK (admin_tip IN ('0', '1'))
);
