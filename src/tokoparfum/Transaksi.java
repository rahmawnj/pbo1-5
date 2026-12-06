package tokoparfum;

import java.util.ArrayList;

public class Transaksi {
    private static int nomorBerikutnya = 1;
    private static int totalTransaksi = 0;
    private static final ArrayList<Transaksi> riwayat = new ArrayList<>();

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
        riwayat.add(this);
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

    public static void tampilkanRiwayatTransaksi() {
        System.out.println("\n=============================== RIWAYAT TRANSAKSI ===============================");
        System.out.printf("| %-10s | %-18s | %-20s | %-6s | %-15s |%n",
                "No. Transaksi", "Pembeli", "Produk", "Jumlah", "Total");
        System.out.println("----------------------------------------------------------------------------------");

        if (riwayat.isEmpty()) {
            System.out.println("|                         Belum ada transaksi berhasil.                         |");
        } else {
            for (Transaksi transaksi : riwayat) {
                System.out.printf("| TRX-%-6d | %-18.18s | %-20.20s | %-6d | Rp%-,12.0f |%n",
                        transaksi.nomorTransaksi,
                        transaksi.namaPembeli,
                        transaksi.produk.getNamaProduk(),
                        transaksi.jumlah,
                        transaksi.total);
            }
        }

        System.out.println("----------------------------------------------------------------------------------");
        System.out.println("Total transaksi berhasil: " + totalTransaksi);
    }

    public static int getTotalTransaksi() {
        return totalTransaksi;
    }
}
