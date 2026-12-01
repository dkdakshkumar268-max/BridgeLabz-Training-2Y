package library;

import book.Book;
import historynode.HistoryNode;

/**
 * Task 3: Browsing History Navigator using a Doubly Linked List.
 */
public class ReadingHistory {
    private HistoryNode head;
    private HistoryNode tail;

    public ReadingHistory() {
        this.head = null;
        this.tail = null;
    }

    /**
     * Insert a viewed book at the end of the list in O(1) time.
     *
     * @param book book viewed by the student
     */
    public void addHistory(Book book) {
        HistoryNode newNode = new HistoryNode(book);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    /**
     * Find and delete the first node matching bookId, updating prev and next pointers.
     *
     * @param bookId ID of the book to remove
     * @return true if deleted, false if not found
     */
    public boolean removeHistory(int bookId) {
        HistoryNode current = head;
        while (current != null) {
            if (current.data.bookId == bookId) {
                if (current == head && current == tail) {
                    head = null;
                    tail = null;
                } else if (current == head) {
                    head = head.next;
                    head.prev = null;
                } else if (current == tail) {
                    tail = tail.prev;
                    tail.next = null;
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                }
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Print browsing history from oldest-to-newest.
     */
    public void displayForward() {
        StringBuilder sb = new StringBuilder("History (Forward): ");
        if (head == null) {
            sb.append("(empty)");
        } else {
            HistoryNode current = head;
            while (current != null) {
                sb.append("[").append(current.data.bookId).append("] ").append(current.data.title);
                if (current.next != null) {
                    sb.append(" <-> ");
                }
                current = current.next;
            }
        }
        System.out.println(sb.toString());
    }

    /**
     * Print browsing history from newest-to-oldest.
     */
    public void displayBackward() {
        StringBuilder sb = new StringBuilder("History (Backward): ");
        if (tail == null) {
            sb.append("(empty)");
        } else {
            HistoryNode current = tail;
            while (current != null) {
                sb.append("[").append(current.data.bookId).append("] ").append(current.data.title);
                if (current.prev != null) {
                    sb.append(" <-> ");
                }
                current = current.prev;
            }
        }
        System.out.println(sb.toString());
    }
}
