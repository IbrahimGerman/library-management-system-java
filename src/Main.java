import java.time.Year;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Library library = new Library("library_data.txt");
        if (library.loadData()) {
            System.out.println("Data loaded from library_data.txt");
        } else {
            addStartingData(library);
            library.saveData();
            System.out.println("No saved data found. Starting data created.");
        }

        int choice = 0;
        while (choice != 7) {
            System.out.println();
            System.out.println("===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Show Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book");
            System.out.println("6. Show Members");
            System.out.println("7. Exit");
            choice = readInt("Enter your choice: ");

            if (choice == 1) {
                String title = readText("Enter title: ");
                String author = readText("Enter author: ");
                int currentYear = Year.now().getValue();
                int year = readInt("Enter year (0 for current year): ");
                while (year != 0 && (year < 1450 || year > currentYear)) {
                    System.out.println("Please enter a valid year.");
                    year = readInt("Enter year (0 for current year): ");
                }
                Book b;
                if (year == 0) {
                    b = library.addBook(title, author);
                } else {
                    b = library.addBook(title, author, year);
                }
                library.saveData();
                System.out.println("Book added with ID " + b.getId() + ".");
            } else if (choice == 2) {
                library.showItems();
            } else if (choice == 3) {
                String bookId = readText("Enter book ID: ");
                String memberId = readText("Enter member ID: ");
                System.out.println(library.issueBook(bookId, memberId));
                library.saveData();
            } else if (choice == 4) {
                String bookId = readText("Enter book ID: ");
                System.out.println(library.returnBook(bookId));
                library.saveData();
            } else if (choice == 5) {
                System.out.println("1. Search by title or author");
                System.out.println("2. Search by year");
                int type = readInt("Enter search type: ");
                ArrayList<LibraryItem> found;
                if (type == 2) {
                    found = library.searchBook(readInt("Enter year: "));
                } else {
                    found = library.searchBook(readText("Enter keyword: "));
                }
                if (found.isEmpty()) {
                    System.out.println("No matching items found.");
                } else {
                    for (LibraryItem item : found) {
                        item.displayInfo();
                    }
                }
            } else if (choice == 6) {
                library.showPeople();
            } else if (choice == 7) {
                library.saveData();
                System.out.println("Data saved. Goodbye!");
            } else {
                System.out.println("Invalid choice. Please enter 1 to 7.");
            }
        }
    }

    static void addStartingData(Library library) {
        library.addBook("Head First Java", "Kathy Sierra", 2005);
        library.addBook("Clean Code", "Robert C. Martin", 2008);
        library.addBook("Effective Java", "Joshua Bloch", 2018);
        library.addItem(new Magazine("MAG01", "PC World", 42, 2024));
        library.addPerson(new Member("MEM01", "Ali Hassan", "0300-1234567"));
        library.addPerson(new Member("MEM02", "Ayesha Khan", "0321-7654321"));
        library.addPerson(new Member("MEM03", "Bilal Ahmed", "0333-1122334"));
        library.addPerson(new Librarian("LIB01", "Sara Malik", "0345-9988776", "Morning"));
    }

    static String readText(String prompt) {
        String text = "";
        while (text.isEmpty()) {
            System.out.print(prompt);
            text = sc.nextLine().trim();
            if (text.contains("|")) {
                System.out.println("The | character is not allowed.");
                text = "";
            }
        }
        return text;
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = sc.nextLine().trim();
            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
