package tokoparfum;

public class Transaksi {
    private static int nomorBerikutnya = 1;
    private static int totalTransaksi = 0;

    private final int nomorTransaksi;
    private String namaPembeli;
    private Produk produk;
    private int jumlah;
    private float total;

    public Transaksi(String namaPembeli, Produk produk, int jumlah) {
        this.nomorTransaksi = nomorBerikutnya++;
        this.namaPembeli = namaPembeli;
        this.produk = produk;
        this.jumlah = jumlah;
        this.total = 0;
    }

    public boolean prosesPembelian() {
        if (produk == null || jumlah <= 0) return false;
        if (!produk.kurangiStok(jumlah)) return false;

        // Java meneruskan nilai referensi objek sebagai pass-by-value.
        total = hitungTotal(produk.getHarga(), jumlah);
        totalTransaksi++;
        return true;
    }

    public float hitungTotal(float harga, int jumlah) {
        return harga * jumlah;
    }

    public void cetakStruk() {
        System.out.println("\n========== STRUK TOKO PARFUM ==========");
        System.out.println("No. Transaksi : TRX-" + nomorTransaksi);
        System.out.println("Pembeli       : " + namaPembeli);
        System.out.println("Produk        : " + produk.getNamaProduk());
        System.out.println("Jenis         : " + produk.getJenisParfum());
        System.out.println("Jumlah        : " + jumlah);
        System.out.printf("Harga satuan  : Rp%,.0f%n", produk.getHarga());
        System.out.printf("Total bayar   : Rp%,.0f%n", total);
        System.out.println("=======================================");
    }

    public static int getTotalTransaksi() {
        return totalTransaksi;
    }
}
