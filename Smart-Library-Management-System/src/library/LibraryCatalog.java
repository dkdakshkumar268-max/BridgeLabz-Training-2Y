package library;

import node.BookNode;

/**
 * Catalog operations on a Singly Linked List of books (Tasks 1 & 2).
 */
public class LibraryCatalog {

    /**
     * Task 1: Remove duplicate books from a sorted Singly Linked List in-place.
     * Uses O(1) auxiliary space by updating next pointers directly.
     *
     * @param head head of the sorted singly linked list
     * @return head of the deduplicated list
     */
    public static BookNode removeDuplicates(BookNode head) {
        if (head == null) {
            return null;
        }

        BookNode current = head;
        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }

    /**
     * Task 2: Recursively search books by partial title (case-insensitive)
     * and print each match during traversal.
     *
     * @param head  current node in the singly linked list
     * @param query partial title keyword to search for
     * @return total number of matching books found
     */
    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null || query == null) {
            return 0;
        }

        int match = 0;
        if (head.data != null && head.data.title != null
                && head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            match = 1;
        }

        return match + searchByTitleRecursive(head.next, query);
    }

    /**
     * Helper to print the singly linked list catalog.
     *
     * @param head head of the catalog list
     */
    public static void displayCatalog(BookNode head) {
        BookNode current = head;
        StringBuilder sb = new StringBuilder();
        while (current != null) {
            sb.append(current.data).append(" -> ");
            current = current.next;
        }
        sb.append("null");
        System.out.println(sb.toString());
    }
}
