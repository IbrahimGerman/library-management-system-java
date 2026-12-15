# Library Management System (Java)

A console based Library Management System written in Java for my Object Oriented Programming course. It shows the four OOP pillars: encapsulation, inheritance, polymorphism and abstraction.

## Features

- Add new books (with or without a publish year)
- Show all library items (books and magazines)
- Issue a book to a member (a member can keep at most 3 books)
- Return an issued book
- Search books by title/author keyword or by year
- Show all members and librarians
- Data is saved to `library_data.txt`, so it is still there after the program closes

## Classes

| Class | Role |
|---|---|
| `Person` (abstract) | Common data for people: id, name, phone |
| `Member`, `Librarian` | Extend `Person` |
| `LibraryItem` (abstract) | Common data for items: id, title, year |
| `Book`, `Magazine` | Extend `LibraryItem` |
| `Borrowable` (interface) | Issue and return behaviour, implemented by `Book` |
| `Library` | Manages items and people with `ArrayList`, saves and loads the data file |
| `Main` | Menu driven console program |

## How to compile and run

You need JDK 8 or newer.

```
cd src
javac *.java
java Main
```

Or compile into a separate folder:

```
javac -d out src/*.java
java -cp out Main
```

## Menu

```
1. Add Book
2. Show Books
3. Issue Book
4. Return Book
5. Search Book
6. Show Members
7. Exit
```

## Author

Muhammad Ibrahim German
