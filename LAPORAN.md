# Laporan Refactor Toko Buku

Keluaran program setelah refactor sama persis dengan `TokoBukuKotor.java` (dibandingkan setelah setiap commit).

## S — Single Responsibility

**(a) Kode awal yang melanggar**
```java
class Toko {
    ArrayList<Buku> keranjang = new ArrayList<>();
    EmailSender email = new EmailSender();
    FileRiwayat riwayat = new FileRiwayat();
    int hitungOngkir(Buku b) { ... }
    int hargaAkhir(Buku b) { ... }
    String keterangan(Buku b) { ... }
    int totalBayar(String metode, int totalBelanja) { ... }
    void checkout(String pelanggan, String alamatEmail, String metode) { ... }
    String formatRupiah(int angka) { ... }
}
```
**(b) Masalah:** (tulis dengan kalimatmu sendiri)

**(c) Perbaikan:** `Keranjang`, `StrukPrinter`, `Checkout`, `Rupiah`, `FileRiwayat`, `EmailSender`.

## O — Open/Closed

**(a) Kode awal yang melanggar**
```java
int hargaAkhir(Buku b) {
    switch (b.jenis) {
        case "CETAK":
            return b.getHarga() + hitungOngkir(b);
        case "DIGITAL":
            return b.getHarga() * 80 / 100;
        case "AUDIO":
            return b.getHarga() * 90 / 100;
        default:
            return b.getHarga();
    }
}

int totalBayar(String metode, int totalBelanja) {
    if (metode.equals("TUNAI")) {
        return totalBelanja;
    } else if (metode.equals("TRANSFER")) {
        return totalBelanja + 2500;
    } else if (metode.equals("EWALLET")) {
        return totalBelanja * 98 / 100;
    }
    return totalBelanja;
}
```
**(b) Masalah:** (tulis dengan kalimatmu sendiri)

**(c) Perbaikan:** `Buku` dengan turunan `BukuCetak`, `BukuDigital`, `BukuAudio`; interface `MetodeBayar` dengan `Tunai`, `Transfer`, `EWallet`.

## L — Liskov Substitution

**(a) Kode awal yang melanggar**
```java
public int getBeratGram() {
    if (!jenis.equals("CETAK")) {
        throw new UnsupportedOperationException(judul + " tidak punya berat");
    }
    return beratGram;
}
```
**(b) Masalah:** (tulis dengan kalimatmu sendiri)

**(c) Perbaikan:** `Produk` hanya berisi method yang berlaku untuk semua buku; turunan `Buku` bisa dipakai lewat `Produk` tanpa pengecualian.

## I — Interface Segregation

**(a) Kode awal yang melanggar**
```java
interface Produk {
    String getJudul();
    String getPenulis();
    int getHarga();
    int getBeratGram();      // hanya masuk akal untuk buku cetak
    String linkUnduh();      // hanya masuk akal untuk buku digital & audio
    int getDurasiMenit();    // hanya masuk akal untuk buku audio
}
```
**(b) Masalah:** (tulis dengan kalimatmu sendiri)

**(c) Perbaikan:** `DapatDikirim` (berat, hanya `BukuCetak`) dan `DapatDiunduh` (link, hanya `BukuDigital` dan `BukuAudio`).

## D — Dependency Inversion

**(a) Kode awal yang melanggar**
```java
class Toko {
    ArrayList<Buku> keranjang = new ArrayList<>();
    EmailSender email = new EmailSender();
    FileRiwayat riwayat = new FileRiwayat();
```
**(b) Masalah:** (tulis dengan kalimatmu sendiri)

**(c) Perbaikan:** `Checkout` menerima `StrukPrinter`, `PenyimpanRiwayat` (interface), dan `PengirimNotifikasi` (interface) lewat constructor; hanya `main` di `TokoBukuSolid` yang memanggil `new`.

## Bagian yang tidak diberi abstraksi (YAGNI/KISS)

Menurut saya, ada tiga bagian yang sengaja tidak saya beri abstraksi. Pertama, `Rupiah` hanya class utilitas dengan satu method statis. Format rupiah hanya ada satu dan tidak ada tanda-tanda akan diganti, jadi membuat interface `Formatter` hanya menambah berkas tanpa manfaat. Kedua, `StrukPrinter` tetap class konkret. Soal hanya meminta satu bentuk struk di konsol; kalau nanti ada struk PDF atau HTML, baru saat itu interface-nya dibuat. Ketiga, rumus diskon dan ongkir tidak saya pisahkan menjadi class strategi sendiri, misalnya `Diskon` atau `HitungOngkir`. Rumusnya pendek, hanya dipakai di satu class buku, dan tidak ada pihak lain yang perlu menggantinya. Memisahkannya hanya membuat pembaca berpindah-pindah berkas untuk memahami satu perhitungan. Prinsipnya, abstraksi baru dibuat saat ada alasan nyata untuk berubah atau lebih dari satu implementasi (seperti `MetodeBayar` dan hierarki `Buku`), bukan sekadar karena bisa.