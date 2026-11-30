-- =====================================================
--  DATABASE CARWASH (MySQL)
-- =====================================================
DROP DATABASE IF EXISTS carwash_db;
CREATE DATABASE carwash_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE carwash_db;

CREATE TABLE pelanggan (
    id_pelanggan      INT AUTO_INCREMENT PRIMARY KEY,
    nama              VARCHAR(100) NOT NULL,
    no_hp             VARCHAR(20),
    plat_nomor        VARCHAR(15)  NOT NULL,
    jenis_kendaraan   VARCHAR(30)  NOT NULL DEFAULT 'Mobil',
    created_at        TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE paket_layanan (
    id_paket     INT AUTO_INCREMENT PRIMARY KEY,
    nama_paket   VARCHAR(100) NOT NULL,
    harga        DECIMAL(12,2) NOT NULL,
    deskripsi    VARCHAR(255)
) ENGINE=InnoDB;

CREATE TABLE transaksi (
    id_transaksi  INT AUTO_INCREMENT PRIMARY KEY,
    id_pelanggan  INT NOT NULL,
    tanggal       DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    total         DECIMAL(12,2) NOT NULL DEFAULT 0,
    bayar         DECIMAL(12,2) NOT NULL DEFAULT 0,
    kembalian     DECIMAL(12,2) NOT NULL DEFAULT 0,
    metode_bayar  ENUM('TUNAI','QRIS','TRANSFER') NOT NULL DEFAULT 'TUNAI',
    status        ENUM('LUNAS','BATAL') NOT NULL DEFAULT 'LUNAS',
    CONSTRAINT fk_trx_pelanggan FOREIGN KEY (id_pelanggan)
        REFERENCES pelanggan(id_pelanggan) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE TABLE detail_transaksi (
    id_detail     INT AUTO_INCREMENT PRIMARY KEY,
    id_transaksi  INT NOT NULL,
    id_paket      INT NOT NULL,
    jumlah        INT NOT NULL DEFAULT 1,
    harga_satuan  DECIMAL(12,2) NOT NULL,
    subtotal      DECIMAL(12,2) NOT NULL,
    CONSTRAINT fk_dt_trx   FOREIGN KEY (id_transaksi) REFERENCES transaksi(id_transaksi) ON DELETE CASCADE,
    CONSTRAINT fk_dt_paket FOREIGN KEY (id_paket)     REFERENCES paket_layanan(id_paket) ON DELETE RESTRICT
) ENGINE=InnoDB;

CREATE INDEX idx_trx_tanggal ON transaksi(tanggal);

-- ---------- DATA AWAL ----------
INSERT INTO paket_layanan (nama_paket, harga, deskripsi) VALUES
('Cuci Reguler Motor',   15000, 'Cuci body motor + keringkan'),
('Cuci Reguler Mobil',   40000, 'Cuci body mobil + vakum ringan'),
('Cuci Premium Mobil',   75000, 'Cuci body + interior + semir ban'),
('Cuci Salon Mobil',    150000, 'Cuci lengkap + wax + pembersih mesin'),
('Poles Body',          250000, 'Poles body mobil'),
('Vakum Interior',       20000, 'Vakum seluruh interior');

INSERT INTO pelanggan (nama, no_hp, plat_nomor, jenis_kendaraan) VALUES
('Budi Santoso', '081234567890', 'L 1234 AB', 'Mobil'),
('Siti Aminah',  '085712345678', 'W 5678 CD', 'Motor'),
('Andi Wijaya',  '082111222333', 'N 9012 EF', 'Mobil');
