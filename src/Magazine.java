public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(String id, String title, int issueNumber, int year) {
        super(id, title, year);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    @Override
    public String getType() {
        return "Magazine";
    }

    @Override
    public String toFileLine() {
        return "MAGAZINE|" + getId() + "|" + getTitle() + "|" + issueNumber + "|" + getYear();
    }

    @Override
    public void displayInfo() {
        System.out.println("[Magazine] " + getId() + " | " + getTitle() + " | Issue " + issueNumber
                + " | " + getYear() + " | Reading room only");
    }
}
