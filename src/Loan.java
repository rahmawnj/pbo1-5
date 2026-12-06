public class Loan {
    private String id;
    private Member member;
    private Book book;
    private boolean returned;

    public Loan(String id, Member member, Book book) {
        this.id = id;
        this.member = member;
        this.book = book;
        this.returned = false;
    }

    public String getId() { return id; }
    public boolean isReturned() { return returned; }

    public void returnBook() {
        returned = true;
        book.setAvailable(true);
    }

    public void displayInfo() {
        String status = returned ? "Sudah dikembalikan" : "Sedang dipinjam";
        System.out.println(id + " | " + member.getName() + " | "
                + book.getTitle() + " | " + status);
    }
}
