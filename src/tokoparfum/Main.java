package tokoparfum;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final String NAMA_TOKO = "Aroma Parfum Store";
    private static final Scanner input = new Scanner(System.in);
    private static final ArrayList<Produk> katalog = new ArrayList<>();

    static {
        System.out.println("Menyiapkan katalog " + NAMA_TOKO + "...");
    }

    public static void main(String[] args) {
        isiKatalog();
        System.out.println("\n==================================");
        System.out.println("       SELAMAT DATANG DI");
        System.out.println("       " + NAMA_TOKO.toUpperCase());
        System.out.println("==================================");

        boolean berjalan = true;
        while (berjalan) {
            tampilkanMenu();
            System.out.print("Pilih menu: ");

            if (!input.hasNextInt()) {
                System.out.println("Input harus berupa angka.");
                input.nextLine();
                continue;
            }

            int pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1: tampilkanKatalog(); break;
                case 2: lakukanPembelian(); break;
                case 3: kelolaStok(); break;
                case 4:
                    System.out.println("Total transaksi berhasil: "
                            + Transaksi.getTotalTransaksi());
                    break;
                case 0:
                    berjalan = false;
                    System.out.println("Terima kasih sudah berbelanja!");
                    break;
                default: System.out.println("Menu tidak tersedia.");
            }
        }
        input.close();
    }

    private static void isiKatalog() {
        katalog.add(new ParfumOriginal("P001", "Sauvage", 185000, 10,
                "Dior", "Fresh spicy", 100));
        katalog.add(new ParfumOriginal("P002", "Bleu de Chanel", 210000, 8,
                "Chanel", "Woody aromatic", 100));
        katalog.add(new ParfumDecant("P003", "Libre Decant", 35000, 20,
                "YSL", "Floral vanilla", 10));
        katalog.add(new ParfumDecant("P004", "Eros Decant", 30000, 15,
                "Versace", "Fresh sweet", 10));
    }

    private static void tampilkanMenu() {
        System.out.println("\n------------- MENU -------------");
        System.out.println("1. Lihat katalog parfum");
        System.out.println("2. Beli parfum");
        System.out.println("3. Tambah / atur stok");
        System.out.println("4. Lihat jumlah transaksi");
        System.out.println("0. Keluar");
        System.out.println("--------------------------------");
    }

    private static void tampilkanKatalog() {
        System.out.println("\n=============================== KATALOG PARFUM ===============================");
        System.out.printf("| %-6s | %-22s | %-14s | %-5s | %-10s |%n",
                "Kode", "Nama", "Harga", "Stok", "Status");
        System.out.println("-------------------------------------------------------------------------------");
        for (Produk produk : katalog) {
            produk.tampilkanInfo();
        }
        System.out.println("-------------------------------------------------------------------------------");
    }


    private static void kelolaStok() {
        tampilkanKatalog();
        System.out.print("\nMasukkan kode parfum: ");
        String kode = input.nextLine().trim();
        Produk produkDipilih = null;
        for (Produk produk : katalog) {
            if (produk.getKode().equalsIgnoreCase(kode)) { produkDipilih = produk; break; }
        }
        if (produkDipilih == null) { System.out.println("Kode parfum tidak ditemukan."); return; }
        System.out.println("Stok saat ini: " + produkDipilih.getStok());
        System.out.println("1. Tambah stok");
        System.out.println("2. Atur jumlah stok");
        System.out.print("Pilih tindakan: ");
        if (!input.hasNextInt()) { System.out.println("Input harus berupa angka."); input.nextLine(); return; }
        int tindakan = input.nextInt(); input.nextLine();
        if (tindakan != 1 && tindakan != 2) { System.out.println("Pilihan tidak tersedia."); return; }
        System.out.print(tindakan == 1 ? "Jumlah stok yang ditambahkan: " : "Jumlah stok baru: ");
        if (!input.hasNextInt()) { System.out.println("Jumlah harus berupa angka."); input.nextLine(); return; }
        int jumlah = input.nextInt(); input.nextLine();
        if (tindakan == 1) {
            if (jumlah <= 0) { System.out.println("Jumlah penambahan harus lebih dari 0."); return; }
            produkDipilih.tambahStok(jumlah, "Penambahan stok");
        } else if (!produkDipilih.aturStok(jumlah)) {
            System.out.println("Stok tidak boleh kurang dari 0."); return;
        }
        System.out.println("Stok berhasil diperbarui: " + produkDipilih.getStok());
    }

    private static void lakukanPembelian() {
        tampilkanKatalog();
        System.out.print("\nMasukkan kode parfum: ");
        String kode = input.nextLine().trim();

        Produk produkDipilih = null;
        for (Produk produk : katalog) {
            if (produk.getKode().equalsIgnoreCase(kode)) {
                produkDipilih = produk;
                break;
            }
        }

        if (produkDipilih == null) {
            System.out.println("Kode parfum tidak ditemukan.");
            return;
        }
        if (!produkDipilih.isTersedia()) {
            System.out.println("Stok parfum sedang habis.");
            return;
        }

        System.out.print("Nama pembeli: ");
        String namaPembeli = input.nextLine().trim();
        if (namaPembeli.isEmpty()) {
            System.out.println("Nama pembeli tidak boleh kosong.");
            return;
        }

        System.out.print("Jumlah beli: ");
        if (!input.hasNextInt()) {
            System.out.println("Jumlah harus berupa angka.");
            input.nextLine();
            return;
        }

        int jumlah = input.nextInt();
        input.nextLine();
        if (jumlah <= 0) {
            System.out.println("Jumlah pembelian minimal 1.");
            return;
        } else if (jumlah > produkDipilih.getStok()) {
            System.out.println("Stok tidak mencukupi. Stok tersedia: "
                    + produkDipilih.getStok());
            return;
        }

        Transaksi transaksi = new Transaksi(namaPembeli, produkDipilih, jumlah);
        if (transaksi.prosesPembelian()) transaksi.cetakStruk();
        else System.out.println("Pembelian gagal diproses.");
    }
}
