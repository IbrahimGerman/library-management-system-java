public class Librarian extends Person {
    private String shift;

    public Librarian(String id, String name, String phone, String shift) {
        super(id, name, phone);
        this.shift = shift;
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    @Override
    public String getRole() {
        return "Librarian";
    }

    @Override
    public String toFileLine() {
        return "LIBRARIAN|" + getId() + "|" + getName() + "|" + getPhone() + "|" + shift;
    }

    @Override
    public void displayInfo() {
        System.out.println("Librarian: " + getId() + " | " + getName() + " | " + getPhone()
                + " | Shift: " + shift);
    }
}
