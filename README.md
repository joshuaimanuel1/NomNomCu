# 🧁 NomNomCu Confectionery

Ini adalah aplikasi konsol (CLI) untuk sebuah toko kue fiksi bernama "NomNom Co." Proyek ini dikembangkan sebagai studi kasus untuk mata kuliah **Framework Layer Architecture** dengan tujuan utama untuk mengimplementasikan pola-pola desain perangkat lunak (software design patterns) fundamental. Aplikasi ini menyimulasikan proses pemesanan kue, menangani berbagai jenis pembayaran dengan kalkulasi unik, dan menyimpan data transaksi selama aplikasi berjalan.

## 🧩 Fitur Utama

- **Pembuatan Kue Dinamis**: Membuat objek kue (`Cupcake` atau `Tart`) secara fleksibel menggunakan **Factory Pattern**.
- **Sistem Pembayaran Adaptif**: Memproses berbagai metode pembayaran (Cash, Transfer, Crypto) menggunakan **Adapter Pattern**.
- **Kalkulasi Harga Unik**: Menerapkan logika harga yang berbeda untuk setiap jenis pembayaran (+10% untuk Transfer, +50% untuk Crypto).
- **Penyimpanan Data Terpusat**: Mengelola semua data transaksi dalam satu repositori tunggal selama runtime menggunakan **Singleton Pattern**.
- **Tampilan Pesanan**: Menampilkan daftar semua pesanan yang telah berhasil dibuat.

---

## 🏗️ Pola Desain & Teknologi yang Digunakan

Proyek ini menekankan pada implementasi pola desain untuk menyelesaikan masalah-masalah spesifik dalam pengembangan perangkat lunak.

### Pola Desain (Design Patterns)

- **Factory Pattern**: Digunakan untuk memisahkan logika pembuatan objek kue (`Cupcake` dan `Tart`) dari kode utama. `ConfectioneryFactory` bertanggung jawab penuh untuk membuat instansi objek yang tepat berdasarkan permintaan, sehingga membuat sistem lebih mudah untuk dikembangkan jika ada jenis kue baru di masa depan.

- **Singleton Pattern**: Diterapkan pada kelas `TransactionRepository` untuk memastikan bahwa hanya ada **satu instansi** dari repositori data di seluruh aplikasi. Ini menjamin adanya satu sumber kebenaran (single source of truth) untuk semua data transaksi.

- **Adapter Pattern**: Digunakan untuk mengintegrasikan metode pembayaran baru (`Transfer` dan `Crypto`) yang memiliki antarmuka dan logika yang tidak kompatibel dengan sistem pembayaran `Cash` yang sudah ada. `TransferPaymentAdapter` dan `CryptoPaymentAdapter` "menerjemahkan" logika unik mereka agar sesuai dengan antarmuka `Payment` standar.

### Teknologi

- **Bahasa**: Java (JavaSE-11)
- **IDE**: Eclipse
- **Version Control**: Git & GitHub

---

## 🏁 Cara Menjalankan Proyek

Untuk menjalankan proyek ini di lingkungan lokal Anda, ikuti langkah-langkah berikut.

### 1. Clone Repository

Buka terminal atau Git Bash, lalu clone repository ini ke komputer Anda.

```bash
git clone [https://github.com/joshuaimanuel1/NomNomCu.git](https://github.com/joshuaimanuel1/NomNomCu.git)
cd NomNomCu
