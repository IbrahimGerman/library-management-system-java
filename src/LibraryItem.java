public abstract class LibraryItem {
    private String id;
    private String title;
    private int year;

    public LibraryItem(String id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year > 0) {
            this.year = year;
        }
    }

    public abstract String getType();

    public abstract String toFileLine();

    public void displayInfo() {
        System.out.println("[" + getType() + "] " + id + " | " + title + " | " + year);
    }
}
