import java.util.ArrayList;
import java.util.List;

public class Keranjang {
    private final List<Produk> semua = new ArrayList<>();
    private final List<DapatDikirim> dikirim = new ArrayList<>();
    private final List<DapatDiunduh> diunduh = new ArrayList<>();

    public void tambah(Produk p) {
        semua.add(p);
    }

    public <T extends Produk & DapatDikirim> void tambahDikirim(T p) {
        semua.add(p);
        dikirim.add(p);
    }

    public <T extends Produk & DapatDiunduh> void tambahDiunduh(T p) {
        semua.add(p);
        diunduh.add(p);
    }

    public List<Produk> getProduk() { return semua; }
    public List<DapatDiunduh> getDiunduh() { return diunduh; }
    public int jumlah() { return semua.size(); }

    public int totalBelanja() {
        int total = 0;
        for (Produk p : semua) total += p.hargaAkhir();
        return total;
    }

    public int totalBerat() {
        int total = 0;
        for (DapatDikirim d : dikirim) total += d.getBeratGram();
        return total;
    }
}