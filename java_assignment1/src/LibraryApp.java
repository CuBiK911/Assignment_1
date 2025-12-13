import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LibraryApp {

    private List<Book> books = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        LibraryApp app = new LibraryApp();
        app.run();
    }

    public void run() {
        int choice;

        do {
            printMenu();
            choice = readInt("Choose an option: ");

            switch (choice) {
                case 1: printAllBooks(); break;
                case 2 :addNewBook(); break;
                case 3 : searchByTitle(); break;
                case 4 : borrowBook(); break;
                case 5 : returnBook(); break;
                case 6 : deleteBookById();break;
                case 7 : System.out.println("end"); break;
                default : System.out.println("err");
            }

        } while (choice != 7);

        scanner.close();
    }
    private void printMenu() {
        System.out.println("\nWelcome to Library App!");
        System.out.println("1. Print all books");
        System.out.println("2. Add new book");
        System.out.println("3. Search books by title");
        System.out.println("4. Borrow a book");
        System.out.println("5. Return a book");
        System.out.println("6. Delete a book by id");
        System.out.println("7. Quit");
    }
    private void printAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }

        for (Book book : books) {
            System.out.println(book);
        }
    }
    private void addNewBook() {
        try {
            System.out.print("Enter title: ");
            String title = scanner.nextLine();

            System.out.print("Enter author: ");
            String author = scanner.nextLine();

            int year = readInt("Enter year: ");

            Book book = new Book(title, author, year);
            books.add(book);

            System.out.println("Book added successfully.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    private void searchByTitle() {
        System.out.print("Enter part of the title: ");
        String query = scanner.nextLine().toLowerCase();

        boolean found = false;

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(query)) {
                System.out.println(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching books found.");
        }
    }
    private void borrowBook() {
        int id = readInt("Enter book id: ");

        Book book = findBookById(id);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (book.isAvailable()) {
            book.markAsBorrowed();
            System.out.println("Book borrowed successfully.");
        } else {
            System.out.println("Book is already borrowed.");
        }
    }
    private void returnBook() {
        int id = readInt("Enter book id: ");

        Book book = findBookById(id);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (!book.isAvailable()) {
            book.markAsReturned();
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Book was not borrowed.");
        }
    }
    private void deleteBookById() {
        int id = readInt("Enter book id: ");

        Book book = findBookById(id);

        if (book != null) {
            books.remove(book);
            System.out.println("Book deleted successfully.");
        } else {
            System.out.println("Book not found.");
        }
    }
    private Book findBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    // Helper: safe integer input
    private int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}