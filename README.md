# Carwash (Java + Ant + MySQL + Swing)

## Persiapan
1. Import `database.sql` ke MySQL (membuat database `carwash_db` + data contoh):
   `mysql -u root -p < database.sql`
2. Download MySQL Connector/J (file .jar) dan taruh di folder `lib/`.
3. Sesuaikan USER/PASSWORD di `src/carwash/config/Database.java`.

## Menjalankan
- `ant run`   : compile + jalankan aplikasi
- `ant jar`   : membuat `dist/carwash.jar` (jalankan: `java -jar dist/carwash.jar`)
- `ant clean` : hapus hasil build

Membutuhkan JDK 8+ dan Apache Ant.
