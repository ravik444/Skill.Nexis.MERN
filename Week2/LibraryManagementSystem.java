import java.util.ArrayList;
import java.util.Scanner;

abstract class User {
    private String name;
    private int userId;

    public User(String name, int userId) {
        this.name = name;
        this.userId = userId;
    }
    public String getName() { return name; }
    public int getUserId() { return userId; }
    public abstract void borrowBook(Book book);
    public abstract void returnBook(Book book);
}

class Member extends User {
    public Member(String name, int userId) { super(name, userId); }

    @Override
    public void borrowBook(Book book) {
        if (book != null && book.isAvailable()) {
            book.setAvailable(false);
            System.out.println(getName() + " borrowed: " + book.getTitle());
        } else {
            System.out.println("Book not found or not available.");
        }
    }

    @Override
    public void returnBook(Book book) {
        if (book != null && !book.isAvailable()) {
            book.setAvailable(true);
            System.out.println(getName() + " returned: " + book.getTitle());
        } else {
            System.out.println("Book not found or is not currently borrowed.");
        }
    }
}

class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean available = true;

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
    }
    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public void displayDetails() {
        System.out.println(bookId + " | " + title + " | " + author + " | "
                + (available ? "Available" : "Borrowed"));
    }
}

class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully.");
    }
    public Book findBook(int id) {
        for (Book book : books) {
            if (book.getBookId() == id) return book;
        }
        return null;
    }
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("ID | Title | Author | Status");
        for (Book book : books) book.displayDetails();
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        Member member = new Member("Student", 101);
        int choice;

        do {
            System.out.println("\\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author name: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;
                case 2:
                    library.displayBooks();
                    break;
                case 3:
                    System.out.print("Enter book ID to borrow: ");
                    member.borrowBook(library.findBook(sc.nextInt()));
                    break;
                case 4:
                    System.out.print("Enter book ID to return: ");
                    member.returnBook(library.findBook(sc.nextInt()));
                    break;
                case 5:
                    System.out.println("Thank you for using the library system.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);
        sc.close();
    }
}
