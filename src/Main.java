import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final ArrayList<Book> books = new ArrayList<>();
    private static final ArrayList<Member> members = new ArrayList<>();
    private static final ArrayList<Loan> loans = new ArrayList<>();
    private static int nextLoanNumber = 1;

    public static void main(String[] args) {
        seedData();
        int choice;

        do {
            System.out.println("\n=== SISTEM PEMINJAMAN BUKU ===");
            System.out.println("1. Lihat buku");
            System.out.println("2. Lihat anggota");
            System.out.println("3. Pinjam buku");
            System.out.println("4. Kembalikan buku");
            System.out.println("5. Lihat transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            choice = readInt();

            switch (choice) {
                case 1 -> showBooks();
                case 2 -> showMembers();
                case 3 -> borrowBook();
                case 4 -> returnBook();
                case 5 -> showLoans();
                case 0 -> System.out.println("Terima kasih.");
                default -> System.out.println("Menu tidak tersedia.");
            }
        } while (choice != 0);
    }

    private static void seedData() {
        books.add(new Book("B001", "Laskar Pelangi", "Andrea Hirata"));
        books.add(new Book("B002", "Bumi", "Tere Liye"));
        books.add(new Book("B003", "Negeri 5 Menara", "Ahmad Fuadi"));

        members.add(new Member("A001", "Rahma"));
        members.add(new Member("A002", "Dina"));
    }

    private static int readInt() {
        while (!input.hasNextInt()) {
            System.out.print("Masukkan angka: ");
            input.next();
        }
        int value = input.nextInt();
        input.nextLine();
        return value;
    }

    private static void showBooks() {
        System.out.println("\nID | Judul | Penulis | Status");
        for (Book book : books) book.displayInfo();
    }

    private static void showMembers() {
        System.out.println("\nID | Nama | Peran");
        for (Member member : members) {
            System.out.println(member.getId() + " | " + member.getName()
                    + " | " + member.getRole());
        }
    }

    private static void borrowBook() {
        System.out.print("Masukkan ID anggota: ");
        String memberId = input.nextLine();
        System.out.print("Masukkan ID buku: ");
        String bookId = input.nextLine();

        Member member = findMember(memberId);
        Book book = findBook(bookId);

        if (member == null) {
            System.out.println("Anggota tidak ditemukan.");
        } else if (book == null) {
            System.out.println("Buku tidak ditemukan.");
        } else if (!book.isAvailable()) {
            System.out.println("Buku sedang dipinjam.");
        } else {
            String loanId = String.format("P%03d", nextLoanNumber++);
            loans.add(new Loan(loanId, member, book));
            book.setAvailable(false);
            System.out.println("Peminjaman berhasil. ID transaksi: " + loanId);
        }
    }

    private static void returnBook() {
        System.out.print("Masukkan ID transaksi: ");
        String loanId = input.nextLine();

        for (Loan loan : loans) {
            if (loan.getId().equalsIgnoreCase(loanId) && !loan.isReturned()) {
                loan.returnBook();
                System.out.println("Buku berhasil dikembalikan.");
                return;
            }
        }
        System.out.println("Transaksi aktif tidak ditemukan.");
    }

    private static void showLoans() {
        if (loans.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        System.out.println("\nID Transaksi | Anggota | Buku | Status");
        for (Loan loan : loans) loan.displayInfo();
    }

    // Parameter digunakan untuk mencari data berdasarkan ID.
    private static Member findMember(String id) {
        for (Member member : members) {
            if (member.getId().equalsIgnoreCase(id)) return member;
        }
        return null;
    }

    private static Book findBook(String id) {
        for (Book book : books) {
            if (book.getId().equalsIgnoreCase(id)) return book;
        }
        return null;
    }
}
