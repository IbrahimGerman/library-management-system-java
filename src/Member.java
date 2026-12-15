public class Member extends Person {
    public static final int MAX_BOOKS = 3;
    private int booksIssued;

    public Member(String id, String name, String phone) {
        super(id, name, phone);
        this.booksIssued = 0;
    }

    public int getBooksIssued() {
        return booksIssued;
    }

    public void setBooksIssued(int booksIssued) {
        if (booksIssued >= 0) {
            this.booksIssued = booksIssued;
        }
    }

    public boolean canBorrow() {
        return booksIssued < MAX_BOOKS;
    }

    public void addIssuedBook() {
        booksIssued++;
    }

    public void removeIssuedBook() {
        if (booksIssued > 0) {
            booksIssued--;
        }
    }

    @Override
    public String getRole() {
        return "Member";
    }

    @Override
    public String toFileLine() {
        return "MEMBER|" + getId() + "|" + getName() + "|" + getPhone();
    }

    @Override
    public void displayInfo() {
        System.out.println("Member: " + getId() + " | " + getName() + " | " + getPhone()
                + " | Books issued: " + booksIssued + "/" + MAX_BOOKS);
    }
}
