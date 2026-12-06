package tokoparfum;

public class Parfum extends Produk {
    private String merek;
    private String aroma;
    private String kategoriDasar;

    public Parfum(String kode, String namaProduk, float harga, int stok,
                  String merek, String aroma) {
        this(kode, namaProduk, harga, stok, merek, aroma, "Parfum");
    }

    public Parfum(String kode, String namaProduk, float harga, int stok,
                  String merek, String aroma, String jenis) {
        super(kode, namaProduk, harga, stok);
        this.merek = merek;
        this.aroma = aroma;
        this.kategoriDasar = jenis;
    }

    public String getMerek() { return merek; }
    public String getAroma() { return aroma; }

    @Override
    public String getJenisParfum() {
        return kategoriDasar + " " + merek;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("         Merek: " + merek + " | Aroma: " + aroma
                + " | Jenis: " + getJenisParfum());
    }
}
