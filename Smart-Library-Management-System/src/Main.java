import book.Book;
import java.util.Scanner;
import library.LibraryCatalog;
import library.ReadingHistory;
import library.ReservationQueue;
import library.ReturnStack;
import node.BookNode;

/**
 * Interactive menu-driven entry point for the Smart Library Management System.
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        BookNode catalogHead = null;
        ReadingHistory history = new ReadingHistory();
        ReturnStack dropBox = new ReturnStack();
        ReservationQueue waitlist = new ReservationQueue();

        System.out.println("=== Smart Library Management System ===");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            System.out.println();

            switch (choice) {
                case 1:
                    Book newBook = readBookFromUser();
                    catalogHead = insertSortedById(catalogHead, newBook);
                    System.out.println("Added to catalog: " + newBook);
                    break;
                case 2:
                    System.out.println("Catalog:");
                    LibraryCatalog.displayCatalog(catalogHead);
                    break;
                case 3:
                    catalogHead = LibraryCatalog.removeDuplicates(catalogHead);
                    System.out.println("Duplicates removed. Unique Catalog:");
                    LibraryCatalog.displayCatalog(catalogHead);
                    break;
                case 4:
                    String query = readNonEmptyString("Enter partial title to search: ");
                    System.out.println("Recursive Search Results for '" + query + "':");
                    int matches = LibraryCatalog.searchByTitleRecursive(catalogHead, query);
                    System.out.println("Total Matches Found: " + matches);
                    break;
                case 5:
                    Book viewedBook = readBookFromUser();
                    history.addHistory(viewedBook);
                    System.out.println("Added to browsing history: " + viewedBook);
                    break;
                case 6:
                    int removeId = readInt("Enter Book ID to remove from history: ");
                    boolean removed = history.removeHistory(removeId);
                    System.out.println(removed
                            ? "Removed book ID " + removeId + " from history."
                            : "Book ID " + removeId + " not found in history.");
                    break;
                case 7:
                    history.displayForward();
                    history.displayBackward();
                    break;
                case 8:
                    Book returnedBook = readBookFromUser();
                    dropBox.returnBook(returnedBook);
                    System.out.println("Book placed in return drop-box: " + returnedBook);
                    break;
                case 9:
                    Book topBook = dropBox.peekTopReturn();
                    System.out.println(topBook != null
                            ? "Top of Drop-Box: " + topBook
                            : "Drop-box is empty");
                    break;
                case 10:
                    Book processed = dropBox.processReturn();
                    if (processed != null) {
                        System.out.println("Processed Return: " + processed);
                    }
                    break;
                case 11:
                    String studentName = readNonEmptyString("Enter student name to join waitlist: ");
                    waitlist.joinWaitlist(studentName);
                    System.out.println(studentName + " added to waitlist.");
                    break;
                case 12:
                    String allocated = waitlist.allocateBook();
                    System.out.println(allocated != null
                            ? "Allocated book to: " + allocated
                            : "Waitlist is empty.");
                    break;
                case 13:
                    waitlist.displayWaitlist();
                    break;
                case 14:
                    runSampleTestCase();
                    break;
                case 0:
                    running = false;
                    System.out.println("Exiting Smart Library Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("---------------------------------------");
        System.out.println("1.  Add Book to Catalog (sorted by ID)");
        System.out.println("2.  Display Catalog");
        System.out.println("3.  Remove Duplicate Books");
        System.out.println("4.  Search Books by Partial Title");
        System.out.println("5.  Add Book to Browsing History");
        System.out.println("6.  Remove Book from History by ID");
        System.out.println("7.  Display History (Forward & Backward)");
        System.out.println("8.  Return Book to Drop-Box (Push)");
        System.out.println("9.  Peek Top Returned Book");
        System.out.println("10. Process Top Return (Pop)");
        System.out.println("11. Join Reservation Waitlist (Enqueue)");
        System.out.println("12. Allocate Book to Next Student (Dequeue)");
        System.out.println("13. Display Waitlist");
        System.out.println("14. Run Built-in Sample Test Case");
        System.out.println("0.  Exit");
        System.out.println("---------------------------------------");
    }

    private static Book readBookFromUser() {
        int id = readInt("Enter Book ID: ");
        String title = readNonEmptyString("Enter Title: ");
        String author = readNonEmptyString("Enter Author: ");
        double price = readDouble("Enter Price: ");
        return new Book(id, title, author, price);
    }

    private static BookNode insertSortedById(BookNode head, Book book) {
        BookNode newNode = new BookNode(book);
        if (head == null || book.bookId < head.data.bookId) {
            newNode.next = head;
            return newNode;
        }
        BookNode current = head;
        while (current.next != null && current.next.data.bookId <= book.bookId) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
        return head;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Input cannot be empty.");
        }
    }

    private static void runSampleTestCase() {
        Book b1 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b2 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b3 = new Book(102, "Java Basics", "James", 300.0);
        Book b4 = new Book(103, "Python Guide", "Guido", 600.0);
        Book b5 = new Book(104, "Database Systems", "Raghu", 500.0);
        Book b6 = new Book(105, "Computer Networks", "Andrew", 700.0);

        BookNode head = new BookNode(b1);
        head.next = new BookNode(b2);
        head.next.next = new BookNode(b3);
        head.next.next.next = new BookNode(b4);
        head.next.next.next.next = new BookNode(b5);
        head.next.next.next.next.next = new BookNode(b6);

        head = LibraryCatalog.removeDuplicates(head);
        System.out.println("Unique Catalog:");
        LibraryCatalog.displayCatalog(head);
        System.out.println();

        String query = "data";
        System.out.println("Recursive Search Results for '" + query + "':");
        int matches = LibraryCatalog.searchByTitleRecursive(head, query);
        System.out.println("Total Matches Found: " + matches);
        System.out.println();

        ReadingHistory history = new ReadingHistory();
        history.addHistory(b1);
        history.addHistory(b3);
        history.addHistory(b5);
        history.removeHistory(102);
        history.displayForward();
        history.displayBackward();
        System.out.println();

        ReturnStack dropBox = new ReturnStack();
        dropBox.returnBook(b1);
        dropBox.returnBook(b4);
        dropBox.returnBook(b6);
        System.out.println("Top of Drop-Box: " + dropBox.peekTopReturn());
        System.out.println("Processed Return: " + dropBox.processReturn());
        System.out.println("Next Top of Drop-Box: " + dropBox.peekTopReturn());
        System.out.println();

        ReservationQueue waitlist = new ReservationQueue();
        waitlist.joinWaitlist("Aarav");
        waitlist.joinWaitlist("Priya");
        waitlist.joinWaitlist("Rohan");
        System.out.println("Allocated book to: " + waitlist.allocateBook());
        waitlist.displayWaitlist();
    }
}
