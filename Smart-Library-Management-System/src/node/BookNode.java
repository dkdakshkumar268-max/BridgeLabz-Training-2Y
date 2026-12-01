package node;

import book.Book;

/**
 * Node for Singly Linked List (Tasks 1 & 2) and Stack (Task 4).
 */
public class BookNode {
    public Book data;
    public BookNode next;

    public BookNode(Book data) {
        this.data = data;
        this.next = null;
    }
}
