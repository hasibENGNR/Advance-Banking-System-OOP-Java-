import java.util.ArrayList;
import java.util.Scanner;

public class LibrarySystem {
    private static final String LOGIN_ID1 = "0112310037";
    private static final String PASSWORD1 = "Hasib";
    private static final String LOGIN_ID2 = "0112310038";
    private static final String PASSWORD2 = "@Hasib123";

    private static String loggedInUser = null; // To store currently logged in user
    private static ArrayList<Book> library = new ArrayList<>(); // ArrayList to store books

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Login step
        System.out.println("Welcome to the Library System.");
        System.out.print("Enter Login ID: ");
        String loginId = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        if ((loginId.equals(LOGIN_ID1) && password.equals(PASSWORD1)) || (loginId.equals(LOGIN_ID2) && password.equals(PASSWORD2))) {
            loggedInUser = loginId;
            System.out.println("Login successful.");

            // Continue with library operations menu
            showMenu(scanner);
        } else {
            System.out.println("Invalid Login ID or Password. Exiting...");
        }

        scanner.close();
    }

    // Method to display menu and handle user actions
    private static void showMenu(Scanner scanner) {
        int choice;
        do {
            System.out.println("\n**** MENU ****");
            System.out.println("1. Add Book");
            System.out.println("2. View Stored Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline character

            switch (choice) {
                case 1:
                    addBook(scanner);
                    break;
                case 2:
                    viewStoredBooks();
                    break;
                case 3:
                    if (loggedInUser != null) {
                        borrowBook(scanner);
                    } else {
                        System.out.println("Please log in to borrow a book.");
                    }
                    break;
                case 4:
                    if (loggedInUser != null) {
                        returnBook(scanner);
                    } else {
                        System.out.println("Please log in to return a book.");
                    }
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                    break;
            }
        } while (choice != 5);
    }

    // Method to add a book to the library
    private static void addBook(Scanner scanner) {
        if (loggedInUser.equals(LOGIN_ID2)) {
            System.out.print("Enter Book Title: ");
            String title = scanner.nextLine();

            System.out.print("Enter Author Name: ");
            String author = scanner.nextLine();

            System.out.print("Enter ISBN Number: ");
            String isbn = scanner.nextLine();

            Book newBook = new Book(title, author, isbn);
            library.add(newBook);
            System.out.println("Book added successfully.");
        } else {
            System.out.println("Only authorized users can add books.");
        }
    }

    // Method to view all stored books in the library
    private static void viewStoredBooks() {
        System.out.println("\nList of Stored Books:");
        if (library.isEmpty()) {
            System.out.println("No books stored in the library.");
        } else {
            for (Book book : library) {
                System.out.println("- " + book.getTitle() + " by " + book.getAuthor());
            }
        }
    }

    // Method to borrow a book from the library
    private static void borrowBook(Scanner scanner) {
        viewStoredBooks();
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Enter your ID: ");
        String id = scanner.nextLine();

        boolean found = false;
        for (Book book : library) {
            if (book.isAvailable()) {
                book.borrowBook();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No available books to borrow.");
        }
    }

    // Method to return a borrowed book to the library
    private static void returnBook(Scanner scanner) {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Enter your ID: ");
        String id = scanner.nextLine();

        boolean found = false;
        for (Book book : library) {
            if (!book.isAvailable()) {
                book.returnBook();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("You do not have any books to return.");
        }
    }
}

class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean available;

    // Constructor to initialize book details
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.available = true; // Initially the book is available
    }

    // Method to borrow the book
    public void borrowBook() {
        if (available) {
            available = false;
            System.out.println("You have borrowed the book: " + title);
        } else {
            System.out.println("Sorry, the book \"" + title + "\" is currently not available.");
        }
    }

    // Method to return the book
    public void returnBook() {
        if (!available) {
            available = true;
            System.out.println("Thank you for returning the book: " + title);
        } else {
            System.out.println("This book \"" + title + "\" is already available in the library.");
        }
    }

    // Method to check if the book is available
    public boolean isAvailable() {
        return available;
    }

    // Getters for title and author
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }
}