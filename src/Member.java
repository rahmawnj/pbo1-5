public class Member extends Person {
    public Member(String id, String name) {
        super(id, name);
    }

    @Override
    public String getRole() {
        return "Anggota";
    }
}
