package library;

import book.Book;
import node.BookNode;

/**
 * Task 4: Book Return Drop-Box implemented as a Linked List Stack (LIFO).
 */
public class ReturnStack {
    private BookNode top;

    public ReturnStack() {
        this.top = null;
    }

    /**
     * Push a returned book onto the top of the stack in O(1) time.
     *
     * @param book returned book
     */
    public void returnBook(Book book) {
        BookNode newNode = new BookNode(book);
        newNode.next = top;
        top = newNode;
    }

    /**
     * Pop and return the top book from the drop-box.
     * Prints "Drop-box is empty" and returns null if empty.
     *
     * @return top book, or null if empty
     */
    public Book processReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty");
            return null;
        }
        Book topBook = top.data;
        top = top.next;
        return topBook;
    }

    /**
     * Peek at the top book without removing it.
     *
     * @return top book, or null if empty
     */
    public Book peekTopReturn() {
        if (top == null) {
            return null;
        }
        return top.data;
    }
}
