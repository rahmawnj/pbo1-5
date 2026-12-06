# Aroma Parfum Store

Aplikasi kasir toko parfum sederhana berbasis Java console untuk tugas PBO sesi 1–5.

## Fitur
- Melihat katalog parfum original dan decant.
- Membeli parfum berdasarkan kode dan jumlah.
- Validasi input dan ketersediaan stok.
- Menghitung total pembayaran dan mencetak struk.
- Memperbarui stok setelah transaksi.
- Menghitung jumlah transaksi berhasil.

## Struktur project
    src/
    └── tokoparfum/
        ├── Main.java
        ├── Produk.java
        ├── Parfum.java
        ├── ParfumOriginal.java
        ├── ParfumDecant.java
        └── Transaksi.java

## Cara menjalankan
Pastikan JDK sudah terpasang. Jalankan dari folder utama:

    javac -d out src/tokoparfum/*.java
    java -cp out tokoparfum.Main

## Penerapan materi PBO sesi 1–5

| Materi | Implementasi |
|---|---|
| Java, JDK, JVM | Dikompilasi menjadi bytecode .class dan dijalankan melalui JVM. |
| Class dan object | Class Produk, Parfum, Transaksi serta objek parfum yang dibuat dengan new. |
| Tipe data | String, int, float, char, dan boolean. |
| Method, static, void | Method menu, katalog, pembelian, dan method static. |
| Constructor | Constructor berparameter untuk menginisialisasi objek. |
| Access modifier | public, private, protected, dan default/package-private. |
| Non-access modifier | static, final, dan abstract. |
| Kontrol alur | if, else if, switch, while, for, break, dan continue. |
| Parameter dan return | Method menerima parameter dan mengembalikan boolean, float, atau String. |
| Overloading | tambahStok(int) dan tambahStok(int, String). |
| Scope dan package | Package tokoparfum serta import Scanner dan ArrayList. |
| Keyword this | Membedakan atribut objek dengan parameter constructor. |
| Passing parameter | Java menggunakan pass-by-value, termasuk saat nilai referensi objek diteruskan. |
| Life cycle dan memory | Pembuatan objek dengan new, heap, constructor, dan pengelolaan memori JVM. |
| Static variable/block/method | Nomor transaksi, jumlah transaksi, konstanta toko, dan static initialization block. |
| Inheritance | Parfum extends Produk; ParfumOriginal dan ParfumDecant extends Parfum. |
| super dan overriding | Constructor subclass memanggil super(...), lalu method getJenisParfum dioverride. |
| protected | namaProduk pada superclass dapat diakses oleh subclass. |

Catatan: data disimpan sementara di memori. Stok dan transaksi kembali ke data awal saat program dijalankan ulang.
