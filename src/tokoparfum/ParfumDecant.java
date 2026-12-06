package tokoparfum;

public class ParfumDecant extends Parfum {
    private int ukuranMl;

    public ParfumDecant(String kode, String nama, float harga, int stok,
                        String merek, String aroma, int ukuranMl) {
        super(kode, nama, harga, stok, merek, aroma);
        this.ukuranMl = ukuranMl;
    }

    @Override
    public String getJenisParfum() {
        return "Decant " + ukuranMl + " ml";
    }
}
