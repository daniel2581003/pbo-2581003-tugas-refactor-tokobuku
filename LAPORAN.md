# Laporan Refactor Toko Buku

Keluaran program setelah refactor sama persis dengan `TokoBukuKotor.java` (sudah dibandingkan dengan `diff`).

## S — Single Responsibility
**(a) Kode awal:** class `Toko` memuat `hitungOngkir`, `hargaAkhir`, `keterangan`, `totalBayar`, dan `checkout` yang mencetak struk, menyimpan riwayat, serta mengirim email.
**(b) Masalah:** satu class punya banyak alasan untuk berubah (aturan harga, format struk, penyimpanan, notifikasi).
**(c) Perbaikan:** `Keranjang` (isi & total), `StrukPrinter` (cetak), `Checkout` (alur proses), `Rupiah` (format), `FileRiwayat`, `EmailSender`.

## O — Open/Closed
**(a) Kode awal:** `switch (b.jenis)` di `hargaAkhir` dan `keterangan`; `if (metode.equals(...))` di `namaMetode` dan `totalBayar`.
**(b) Masalah:** menambah jenis buku atau metode bayar berarti mengedit kode lama di banyak tempat.
**(c) Perbaikan:** `Buku` dengan turunan `BukuCetak`, `BukuDigital`, `BukuAudio` (masing-masing punya `hargaAkhir()` dan `keterangan()`), serta interface `MetodeBayar` dengan `Tunai`, `Transfer`, `EWallet`. Tipe baru cukup berupa class baru.

## L — Liskov Substitution
**(a) Kode awal:** `getBeratGram()` melempar `UnsupportedOperationException` bila `jenis` bukan `"CETAK"`; `linkUnduh()` dan `getDurasiMenit()` juga.
**(b) Masalah:** subtipe tidak bisa menggantikan tipe induknya dengan aman; kode yang memanggil `Produk` bisa crash.
**(c) Perbaikan:** `Produk` hanya berisi method yang berlaku untuk semua buku. Semua turunan `Buku` bisa dipakai lewat `Produk` tanpa pengecualian.

## I — Interface Segregation
**(a) Kode awal:** `interface Produk` memuat `getBeratGram()`, `linkUnduh()`, dan `getDurasiMenit()` untuk semua jenis.
**(b) Masalah:** class dipaksa mengimplementasikan method yang tidak relevan.
**(c) Perbaikan:** `DapatDikirim` (berat, hanya `BukuCetak`) dan `DapatDiunduh` (link, hanya `BukuDigital` & `BukuAudio`). `getDurasiMenit()` dihapus dari interface karena hanya dipakai di `keterangan()` milik `BukuAudio`.

## D — Dependency Inversion
**(a) Kode awal:** `EmailSender email = new EmailSender();` dan `FileRiwayat riwayat = new FileRiwayat();` di dalam `Toko`.
**(b) Masalah:** logika checkout terikat ke implementasi konkret dan sulit diganti atau diuji.
**(c) Perbaikan:** `Checkout` menerima `StrukPrinter`, `PenyimpanRiwayat` (interface), dan `PengirimNotifikasi` (interface) lewat constructor. Hanya `main` di `TokoBukuSolid` yang memanggil `new`.

## Bagian yang tidak diberi abstraksi (YAGNI/KISS)
`Rupiah` dibuat class utilitas statis biasa tanpa interface, dan `StrukPrinter` tetap class konkret, karena hanya ada satu format dan belum ada kebutuhan menggantinya. Diskon dan ongkir juga tidak dipisah ke class strategi tersendiri; cukup dihitung di dalam masing-masing class buku karena aturannya sederhana dan hanya dipakai di satu tempat.