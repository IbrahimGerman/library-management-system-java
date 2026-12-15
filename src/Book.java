public class Book extends LibraryItem implements Borrowable {
    private String author;
    private boolean available;
    private String issuedTo;

    public Book(String id, String title, String author, int year) {
        super(id, title, year);
        this.author = author;
        this.available = true;
        this.issuedTo = "-";
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIssuedTo() {
        return issuedTo;
    }

    public void setIssuedTo(String issuedTo) {
        this.issuedTo = issuedTo;
        this.available = issuedTo.equals("-");
    }

    @Override
    public boolean issueTo(String memberId) {
        if (!available) {
            return false;
        }
        available = false;
        issuedTo = memberId;
        return true;
    }

    @Override
    public void returnItem() {
        available = true;
        issuedTo = "-";
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public String getType() {
        return "Book";
    }

    @Override
    public String toFileLine() {
        return "BOOK|" + getId() + "|" + getTitle() + "|" + author + "|" + getYear()
                + "|" + issuedTo;
    }

    @Override
    public void displayInfo() {
        String status;
        if (available) {
            status = "Available";
        } else {
            status = "Issued to " + issuedTo;
        }
        System.out.println("[Book] " + getId() + " | " + getTitle() + " | " + author
                + " | " + getYear() + " | " + status);
    }
}
