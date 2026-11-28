public class Checkout {
    private final StrukPrinter printer;
    private final PenyimpanRiwayat riwayat;
    private final PengirimNotifikasi notifikasi;

    public Checkout(StrukPrinter printer, PenyimpanRiwayat riwayat, PengirimNotifikasi notifikasi) {
        this.printer = printer;
        this.riwayat = riwayat;
        this.notifikasi = notifikasi;
    }

    public void proses(String pelanggan, String alamatEmail, Keranjang keranjang, MetodeBayar metode) {
        printer.cetak(pelanggan, keranjang, metode);
        String bayar = Rupiah.format(metode.totalBayar(keranjang.totalBelanja()));
        riwayat.simpan(pelanggan + ";" + keranjang.jumlah() + " buku;" + bayar);
        notifikasi.kirim(alamatEmail, "Terima kasih " + pelanggan + ", total bayar " + bayar);
    }
}