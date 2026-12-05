/**
 * 5. Doubly Linked List: Library Management System
 * Operations:
 * 1. Add book at beginning, end, or specific position
 * 2. Remove book by Book ID
 * 3. Search book by Book Title or Author
 * 4. Update book's Availability Status
 * 5. Display all books in forward and reverse order
 * 6. Count total number of books in the library
 */
public class Main {

    static class BookNode {
        int bookId;
        String title;
        String author;
        String genre;
        boolean available;
        BookNode prev;
        BookNode next;

        BookNode(int bookId, String title, String author, String genre, boolean available) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.genre = genre;
            this.available = available;
        }

        @Override
        public String toString() {
            return String.format("ID: %d | %s by %s [%s] | Available: %s",
                    bookId, title, author, genre, available ? "Yes" : "No");
        }
    }

    static class LibraryDoublyLinkedList {
        private BookNode head;
        private BookNode tail;
        private int count;

        public void addAtBeginning(int id, String title, String author, String genre, boolean available) {
            BookNode node = new BookNode(id, title, author, genre, available);
            if (head == null) {
                head = tail = node;
            } else {
                node.next = head;
                head.prev = node;
                head = node;
            }
            count++;
        }

        public void addAtEnd(int id, String title, String author, String genre, boolean available) {
            BookNode node = new BookNode(id, title, author, genre, available);
            if (tail == null) {
                head = tail = node;
            } else {
                tail.next = node;
                node.prev = tail;
                tail = node;
            }
            count++;
        }

        public void addAtPosition(int position, int id, String title, String author, String genre, boolean available) {
            if (position <= 1) {
                addAtBeginning(id, title, author, genre, available);
                return;
            }
            if (position > count) {
                addAtEnd(id, title, author, genre, available);
                return;
            }
            BookNode node = new BookNode(id, title, author, genre, available);
            BookNode curr = head;
            for (int i = 1; i < position - 1; i++) {
                curr = curr.next;
            }
            node.next = curr.next;
            node.prev = curr;
            curr.next.prev = node;
            curr.next = node;
            count++;
        }

        public boolean removeByBookId(int id) {
            BookNode curr = head;
            while (curr != null && curr.bookId != id) {
                curr = curr.next;
            }
            if (curr == null) return false;

            if (curr == head) head = curr.next;
            if (curr == tail) tail = curr.prev;
            if (curr.prev != null) curr.prev.next = curr.next;
            if (curr.next != null) curr.next.prev = curr.prev;

            curr.prev = null;
            curr.next = null;
            count--;
            return true;
        }

        public BookNode searchByTitle(String title) {
            BookNode curr = head;
            while (curr != null) {
                if (curr.title.equalsIgnoreCase(title)) return curr;
                curr = curr.next;
            }
            return null;
        }

        public void searchByAuthor(String author) {
            System.out.println("  Books by '" + author + "':");
            BookNode curr = head;
            boolean found = false;
            while (curr != null) {
                if (curr.author.equalsIgnoreCase(author)) {
                    System.out.println("    " + curr);
                    found = true;
                }
                curr = curr.next;
            }
            if (!found) System.out.println("    [None found]");
        }

        public boolean updateAvailability(int bookId, boolean available) {
            BookNode curr = head;
            while (curr != null) {
                if (curr.bookId == bookId) {
                    curr.available = available;
                    return true;
                }
                curr = curr.next;
            }
            return false;
        }

        public void displayForward() {
            BookNode curr = head;
            while (curr != null) {
                System.out.println("  " + curr);
                curr = curr.next;
            }
        }

        public void displayReverse() {
            BookNode curr = tail;
            while (curr != null) {
                System.out.println("  " + curr);
                curr = curr.prev;
            }
        }

        public int getTotalBooks() {
            return count;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 5. Doubly Linked List: Library Management System ===");
        LibraryDoublyLinkedList library = new LibraryDoublyLinkedList();

        library.addAtEnd(101, "Clean Code", "Robert Martin", "Programming", true);
        library.addAtEnd(102, "Effective Java", "Joshua Bloch", "Programming", true);
        library.addAtBeginning(100, "The Pragmatic Programmer", "Andrew Hunt", "Software", true);
        library.addAtPosition(2, 103, "Clean Architecture", "Robert Martin", "Architecture", false);

        System.out.println("Total Books: " + library.getTotalBooks());
        System.out.println("Forward Order:");
        library.displayForward();

        System.out.println("\nReverse Order:");
        library.displayReverse();

        System.out.println("\nSearch Title 'Effective Java': " + library.searchByTitle("Effective Java"));
        library.searchByAuthor("Robert Martin");

        library.updateAvailability(103, true);
        library.removeByBookId(100);
        System.out.println("\nAfter updating 103 availability and removing 100 (Total=" + library.getTotalBooks() + "):");
        library.displayForward();
    }
}
