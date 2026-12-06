public class Staff extends Person {
    public Staff(String id, String name) {
        super(id, name);
    }

    @Override
    public String getRole() {
        return "Petugas";
    }
}
