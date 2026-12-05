/**
 * 2. Doubly Linked List: Movie Management System
 * Operations:
 * 1. Add movie at beginning, end, or specific position
 * 2. Remove movie by Movie Title
 * 3. Search movie by Director or Rating
 * 4. Display all movies in forward and reverse order
 * 5. Update movie's Rating by Movie Title
 */
public class Main {

    static class MovieNode {
        String title;
        String director;
        int year;
        double rating;
        MovieNode prev;
        MovieNode next;

        MovieNode(String title, String director, int year, double rating) {
            this.title = title;
            this.director = director;
            this.year = year;
            this.rating = rating;
        }

        @Override
        public String toString() {
            return String.format("%s (%d) | Director: %s | Rating: %.1f", title, year, director, rating);
        }
    }

    static class MovieDoublyLinkedList {
        private MovieNode head;
        private MovieNode tail;
        private int size;

        public void addAtBeginning(String title, String director, int year, double rating) {
            MovieNode newNode = new MovieNode(title, director, year, rating);
            if (head == null) {
                head = tail = newNode;
            } else {
                newNode.next = head;
                head.prev = newNode;
                head = newNode;
            }
            size++;
        }

        public void addAtEnd(String title, String director, int year, double rating) {
            MovieNode newNode = new MovieNode(title, director, year, rating);
            if (tail == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
            size++;
        }

        public void addAtPosition(int position, String title, String director, int year, double rating) {
            if (position <= 1) {
                addAtBeginning(title, director, year, rating);
                return;
            }
            if (position > size) {
                addAtEnd(title, director, year, rating);
                return;
            }
            MovieNode newNode = new MovieNode(title, director, year, rating);
            MovieNode curr = head;
            for (int i = 1; i < position - 1; i++) {
                curr = curr.next;
            }
            newNode.next = curr.next;
            newNode.prev = curr;
            curr.next.prev = newNode;
            curr.next = newNode;
            size++;
        }

        public boolean removeByTitle(String title) {
            MovieNode curr = head;
            while (curr != null && !curr.title.equalsIgnoreCase(title)) {
                curr = curr.next;
            }
            if (curr == null) return false;

            if (curr == head) head = curr.next;
            if (curr == tail) tail = curr.prev;
            if (curr.prev != null) curr.prev.next = curr.next;
            if (curr.next != null) curr.next.prev = curr.prev;

            curr.prev = null;
            curr.next = null;
            size--;
            return true;
        }

        public void searchByDirector(String director) {
            System.out.println("  Movies by Director '" + director + "':");
            MovieNode curr = head;
            boolean found = false;
            while (curr != null) {
                if (curr.director.equalsIgnoreCase(director)) {
                    System.out.println("    " + curr);
                    found = true;
                }
                curr = curr.next;
            }
            if (!found) System.out.println("    [None found]");
        }

        public void searchByRating(double minRating) {
            System.out.println("  Movies with Rating >= " + minRating + ":");
            MovieNode curr = head;
            boolean found = false;
            while (curr != null) {
                if (curr.rating >= minRating) {
                    System.out.println("    " + curr);
                    found = true;
                }
                curr = curr.next;
            }
            if (!found) System.out.println("    [None found]");
        }

        public boolean updateRating(String title, double newRating) {
            MovieNode curr = head;
            while (curr != null) {
                if (curr.title.equalsIgnoreCase(title)) {
                    curr.rating = newRating;
                    return true;
                }
                curr = curr.next;
            }
            return false;
        }

        public void displayForward() {
            if (head == null) {
                System.out.println("  [No movies]");
                return;
            }
            MovieNode curr = head;
            while (curr != null) {
                System.out.println("  " + curr);
                curr = curr.next;
            }
        }

        public void displayReverse() {
            if (tail == null) {
                System.out.println("  [No movies]");
                return;
            }
            MovieNode curr = tail;
            while (curr != null) {
                System.out.println("  " + curr);
                curr = curr.prev;
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 2. Doubly Linked List: Movie Management System ===");
        MovieDoublyLinkedList movies = new MovieDoublyLinkedList();

        movies.addAtEnd("Inception", "Christopher Nolan", 2010, 8.8);
        movies.addAtEnd("Interstellar", "Christopher Nolan", 2014, 8.7);
        movies.addAtBeginning("The Matrix", "Wachowskis", 1999, 8.7);
        movies.addAtPosition(2, "Parasite", "Bong Joon-ho", 2019, 8.5);

        System.out.println("Forward Display:");
        movies.displayForward();

        System.out.println("\nReverse Display:");
        movies.displayReverse();

        System.out.println();
        movies.searchByDirector("Christopher Nolan");
        movies.searchByRating(8.7);

        movies.updateRating("Parasite", 8.9);
        movies.removeByTitle("The Matrix");
        System.out.println("\nAfter updating Parasite rating to 8.9 and removing The Matrix:");
        movies.displayForward();
    }
}
