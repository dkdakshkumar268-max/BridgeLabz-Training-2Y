package book;

/**
 * Represents a book in the Smart Library Management System.
 */
public class Book {
    public int bookId;
    public String title;
    public String author;
    public double price;

    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    @Override
    public String toString() {
        return "[" + bookId + "] " + title + " (Rs. " + price + ")";
    }
}
