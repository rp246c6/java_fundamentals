import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LibraryManagementSystem {
  static class Book {
    int id;
    String title;
    String author;
    String status; // "Available" or "Checked Out"
    String borrowerId;
    LocalDate checkoutDate;
    Book(int id, String title, String author) {
      this.id = id;
      this.title = title;
      this.author = author;
      this.status = "Available";
      this.borrowerId = "";
      this.checkoutDate = null;
    }
    @Override
    public String toString() {
      return "ID: " + id + " | " + title + " by " + author + " | Status: " + status;
    }
  }
  static ArrayList<Book> library = new ArrayList<>();
  static int nextId = 1;
  static Scanner scanner = new Scanner(System.in);
  public static void main(String[] args) {
    boolean running = true;
    while (running) {
      System.out.println("\n=== Library Management System ===");
      System.out.println("1. Add a new book");
      System.out.println("2. View all books");
      System.out.println("3. Check out a book");
      System.out.println("4. Return a book");
      System.out.println("5. Calculate late fee");
      System.out.println("6. Search books");
      System.out.println("7. Quit");
      System.out.print("Enter your choice: ");
      int choice = scanner.nextInt();
      scanner.nextLine();
      switch (choice) {
        case 1:
          addBook();
          break;
        case 2:
          viewBooks();
          break;
        case 3:
          checkoutBook();
          break;
        case 4:
          returnBook();
          break;
        case 5:
          calculateLateFee();
          break;
        case 6:
          searchBooks();
          break;
        case 7:
          System.out.println("Goodbye!");
          running = false;
          break;
        default:
          System.out.println("Invalid choice.");
      }
    }
    scanner.close();
  }
  static void addBook() {
    System.out.print("Enter book title: ");
    String title = scanner.nextLine();
    System.out.print("Enter book author: ");
    String author = scanner.nextLine();
    Book book = new Book(nextId++, title, author);
    library.add(book);
    System.out.println("Book added successfully!");
  }
  static void viewBooks() {
    if (library.isEmpty()) {
      System.out.println("No books in the library.");
    } else {
      System.out.println("\n=== Library Books ===");
      for (Book book : library) {
        System.out.println(book);
      }
    }
  }
  static void checkoutBook() {
    System.out.print("Enter Book ID: ");
    int bookId = scanner.nextInt();
    scanner.nextLine();
    System.out.print("Enter borrower ID: ");
    String borrowerId = scanner.nextLine();
    for (Book book : library) {
      if (book.id == bookId && book.status.equals("Available")) {
        book.status = "Checked Out";
        book.borrowerId = borrowerId;
        book.checkoutDate = LocalDate.now();
        System.out.println("Book checked out successfully!");
        return;
      }
    }
    System.out.println("Book not found or already checked out.");
  }
  static void returnBook() {
    System.out.print("Enter book ID to return: ");
    int bookId = scanner.nextInt();
    scanner.nextLine();
    for (Book book : library) {
      if (book.id == bookId && book.status.equals("Checked Out")) {
        book.status = "Available";
        book.borrowerId = "";
        book.checkoutDate = null;
        System.out.println("Book returned successfully!");
        return;
      }
    }
    System.out.println("Book not found or not checked out.");
  }
  static void calculateLateFee() {
    System.out.print("Enter book ID: ");
    int bookId = scanner.nextInt();
    System.out.print("Enter return date (YYYY-MM-DD): ");
    scanner.nextLine();
    String returnDateStr = scanner.nextLine();
    for (Book book : library) {
      if (book.id == bookId && book.checkoutDate != null) {
        LocalDate returnDate = LocalDate.parse(returnDateStr);
        long daysBorrowed = ChronoUnit.DAYS.between(book.checkoutDate, returnDate);
        long daysOverdue = daysBorrowed - 14;
        System.out.println("Days overdue: " + daysOverdue); 
         if (daysOverdue > 0) {
          double lateFee = daysOverdue * 1.0;
          System.out.println("Late fee: $" + String.format("%.2f", lateFee));
        } else {
          System.out.println("No late fee - book returned on time.");
        }
        return;
      }
    }
    System.out.println("Book not found or never checked out.");
  }
  static void searchBooks() {
    System.out.print("Enter search term (title or author): ");
    String searchTerm = scanner.nextLine();
    ArrayList<Book> results = new ArrayList<>();
    for (Book book : library) {
      if (book.title.toLowerCase().contains(searchTerm) || book.author.toLowerCase().contains(searchTerm)) {
        results.add(book);
      }
    }
    if (results.isEmpty()) {
      System.out.println("No books found matching: " + searchTerm);
    } else {
      System.out.println("\n=== Search Results ===");
      for (Book book : results) {
        System.out.println(book);
      }
    }
  }
}
