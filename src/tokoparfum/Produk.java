package tokoparfum;

public abstract class Produk {
    private String kode;
    protected String namaProduk;
    private float harga;
    private int stok;
    private boolean tersedia;
    private final char kodeKategori = 'P';

    public Produk(String kode, String namaProduk, float harga, int stok) {
        this.kode = kode;
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.stok = stok;
        this.tersedia = stok > 0;
    }

    public String getKode() { return kode; }
    public String getNamaProduk() { return namaProduk; }
    public float getHarga() { return harga; }
    public int getStok() { return stok; }
    public boolean isTersedia() { return tersedia; }
    public char getKodeKategori() { return kodeKategori; }

    // Akses default: hanya dapat diakses dari package tokoparfum.
    String ringkasanStok() {
        return namaProduk + " - stok: " + stok;
    }

    public void tambahStok(int jumlah) {
        if (jumlah > 0) {
            stok += jumlah;
            tersedia = true;
        }
    }

    // Overloading: nama method sama, parameter berbeda.
    public void tambahStok(int jumlah, String catatan) {
        tambahStok(jumlah);
        System.out.println("Catatan stok: " + catatan);
    }

    public boolean aturStok(int jumlah) {
        if (jumlah < 0) return false;
        stok = jumlah;
        tersedia = stok > 0;
        return true;
    }

    public boolean kurangiStok(int jumlah) {
        if (jumlah <= 0 || jumlah > stok) return false;
        stok -= jumlah;
        tersedia = stok > 0;
        return true;
    }

    public abstract String getJenisParfum();

    public void tampilkanInfo() {
        System.out.printf("| %-6s | %-22s | Rp%-,12.0f | %-5d | %-10s |%n",
                kode, namaProduk, harga, stok,
                tersedia ? "Tersedia" : "Habis");
    }
}
