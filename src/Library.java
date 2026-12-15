import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Year;
import java.util.ArrayList;

public class Library {
    private String fileName;
    private ArrayList<LibraryItem> items = new ArrayList<>();
    private ArrayList<Person> people = new ArrayList<>();

    public Library(String fileName) {
        this.fileName = fileName;
    }

    public void addItem(LibraryItem item) {
        items.add(item);
    }

    public void addPerson(Person p) {
        people.add(p);
    }

    public Book addBook(String title, String author, int year) {
        String id = "B" + (101 + countBooks());
        Book b = new Book(id, title, author, year);
        items.add(b);
        return b;
    }

    public Book addBook(String title, String author) {
        return addBook(title, author, Year.now().getValue());
    }

    private int countBooks() {
        int count = 0;
        for (LibraryItem item : items) {
            if (item instanceof Book) {
                count++;
            }
        }
        return count;
    }

    public void showItems() {
        if (items.isEmpty()) {
            System.out.println("No items in the library.");
            return;
        }
        for (LibraryItem item : items) {
            item.displayInfo();
        }
        System.out.println("Total items: " + items.size());
    }

    public void showPeople() {
        for (Person p : people) {
            p.displayInfo();
        }
    }

    public LibraryItem findItem(String id) {
        for (LibraryItem item : items) {
            if (item.getId().equalsIgnoreCase(id)) {
                return item;
            }
        }
        return null;
    }

    public Member findMember(String id) {
        for (Person p : people) {
            if (p instanceof Member && p.getId().equalsIgnoreCase(id)) {
                return (Member) p;
            }
        }
        return null;
    }

    public String issueBook(String itemId, String memberId) {
        LibraryItem item = findItem(itemId);
        if (item == null) {
            return "No item found with ID " + itemId + ".";
        }
        if (!(item instanceof Borrowable)) {
            return item.getTitle() + " is a " + item.getType() + " and cannot be issued.";
        }
        Member m = findMember(memberId);
        if (m == null) {
            return "No member found with ID " + memberId + ".";
        }
        if (!m.canBorrow()) {
            return m.getName() + " already has " + Member.MAX_BOOKS + " books.";
        }
        Borrowable b = (Borrowable) item;
        if (!b.issueTo(m.getId())) {
            return item.getTitle() + " is already issued.";
        }
        m.addIssuedBook();
        return item.getTitle() + " issued to " + m.getName() + ".";
    }

    public String returnBook(String itemId) {
        LibraryItem item = findItem(itemId);
        if (item == null || !(item instanceof Book)) {
            return "No book found with ID " + itemId + ".";
        }
        Book b = (Book) item;
        if (b.isAvailable()) {
            return b.getTitle() + " was not issued.";
        }
        Member m = findMember(b.getIssuedTo());
        if (m != null) {
            m.removeIssuedBook();
        }
        b.returnItem();
        return b.getTitle() + " returned successfully.";
    }

    public ArrayList<LibraryItem> searchBook(String keyword) {
        ArrayList<LibraryItem> result = new ArrayList<>();
        String key = keyword.toLowerCase();
        for (LibraryItem item : items) {
            boolean match = item.getTitle().toLowerCase().contains(key);
            if (item instanceof Book && ((Book) item).getAuthor().toLowerCase().contains(key)) {
                match = true;
            }
            if (match) {
                result.add(item);
            }
        }
        return result;
    }

    public ArrayList<LibraryItem> searchBook(int year) {
        ArrayList<LibraryItem> result = new ArrayList<>();
        for (LibraryItem item : items) {
            if (item.getYear() == year) {
                result.add(item);
            }
        }
        return result;
    }

    public void saveData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (LibraryItem item : items) {
                writer.write(item.toFileLine());
                writer.newLine();
            }
            for (Person p : people) {
                writer.write(p.toFileLine());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Could not save data: " + e.getMessage());
        }
    }

    public boolean loadData() {
        File file = new File(fileName);
        if (!file.exists()) {
            return false;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p[0].equals("BOOK")) {
                    Book b = new Book(p[1], p[2], p[3], Integer.parseInt(p[4]));
                    b.setIssuedTo(p[5]);
                    items.add(b);
                } else if (p[0].equals("MAGAZINE")) {
                    int issue = Integer.parseInt(p[3]);
                    items.add(new Magazine(p[1], p[2], issue, Integer.parseInt(p[4])));
                } else if (p[0].equals("MEMBER")) {
                    people.add(new Member(p[1], p[2], p[3]));
                } else if (p[0].equals("LIBRARIAN")) {
                    people.add(new Librarian(p[1], p[2], p[3], p[4]));
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load data: " + e.getMessage());
            return false;
        }
        for (LibraryItem item : items) {
            if (item instanceof Book && !((Book) item).isAvailable()) {
                Member m = findMember(((Book) item).getIssuedTo());
                if (m != null) {
                    m.addIssuedBook();
                }
            }
        }
        return true;
    }
}
