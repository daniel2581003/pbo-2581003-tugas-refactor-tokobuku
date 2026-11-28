public class BukuCetak extends Buku implements DapatDikirim {
    private final int beratGram;

    public BukuCetak(String judul, String penulis, int harga, int beratGram) {
        super(judul, penulis, harga);
        this.beratGram = beratGram;
    }

    @Override public int getBeratGram() { return beratGram; }

    public int hitungOngkir() {
        return ((beratGram + 499) / 500) * 5000;
    }

    @Override public int hargaAkhir() { return getHarga() + hitungOngkir(); }

    @Override public String keterangan() {
        return beratGram + " gram, ongkir " + Rupiah.format(hitungOngkir());
    }
}