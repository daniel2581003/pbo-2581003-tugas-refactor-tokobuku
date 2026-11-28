import java.util.ArrayList;
import java.util.List;

class Toko {
    private final List<Produk> semua = new ArrayList<>();
    private final List<DapatDikirim> dikirim = new ArrayList<>();
    private final List<DapatDiunduh> diunduh = new ArrayList<>();
    private final PenyimpanRiwayat riwayat;
    private final PengirimNotifikasi notifikasi;

    Toko(PenyimpanRiwayat riwayat, PengirimNotifikasi notifikasi) {
        this.riwayat = riwayat;
        this.notifikasi = notifikasi;
    }

    <T extends Produk & DapatDikirim> void tambahDikirim(T p) {
        semua.add(p);
        dikirim.add(p);
    }

    <T extends Produk & DapatDiunduh> void tambahDiunduh(T p) {
        semua.add(p);
        diunduh.add(p);
    }

    void checkout(String pelanggan, String alamatEmail, MetodeBayar metode) {
        System.out.println("================ STRUK =================");
        System.out.println("Pelanggan : " + pelanggan);
        int total = 0;
        for (Produk p : semua) {
            System.out.println(p.getJudul() + " (" + p.getPenulis() + ")");
            System.out.println("  Harga       : " + Rupiah.format(p.getHarga()));
            System.out.println("  Keterangan  : " + p.keterangan());
            System.out.println("  Harga akhir : " + Rupiah.format(p.hargaAkhir()));
            total += p.hargaAkhir();
        }
        int bayar = metode.totalBayar(total);
        System.out.println("-----------------------------------------");
        System.out.println("Total belanja : " + Rupiah.format(total));
        System.out.println("Metode bayar  : " + metode.nama());
        System.out.println("Total bayar   : " + Rupiah.format(bayar));

        int totalBerat = 0;
        for (DapatDikirim d : dikirim) {
            totalBerat += d.getBeratGram();
        }
        System.out.println("Berat kiriman : " + totalBerat + " gram");

        System.out.println("-------------- LINK UNDUH ---------------");
        for (DapatDiunduh d : diunduh) {
            System.out.println(d.linkUnduh());
        }
        System.out.println("-----------------------------------------");

        riwayat.simpan(pelanggan + ";" + semua.size() + " buku;" + Rupiah.format(bayar));
        notifikasi.kirim(alamatEmail, "Terima kasih " + pelanggan + ", total bayar " + Rupiah.format(bayar));
    }
}

public class TokoBukuKotor {
    public static void main(String[] args) {
        Toko toko = new Toko(new FileRiwayat(), new EmailSender());
        toko.tambahDikirim(new BukuCetak("Pemrograman Java", "John Doe", 120000, 750));
        toko.tambahDikirim(new BukuCetak("Algoritma Dasar", "Jane Smith", 95000, 400));
        toko.tambahDiunduh(new BukuDigital("Belajar OOP", "Ani Wijaya", 80000, 12.5));
        toko.tambahDiunduh(new BukuAudio("Kisah Programmer", "Budi Santoso", 60000, 240));
        toko.checkout("Sari", "sari@mail.com", new EWallet());
    }
}