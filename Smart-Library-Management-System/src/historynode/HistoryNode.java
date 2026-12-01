package historynode;

import book.Book;

/**
 * Node for Doubly Linked List (Task 3).
 */
public class HistoryNode {
    public Book data;
    public HistoryNode prev;
    public HistoryNode next;

    public HistoryNode(Book data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}
