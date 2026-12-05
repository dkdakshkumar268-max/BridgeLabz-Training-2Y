/**
 * 9. Circular Linked List: Online Ticket Reservation System
 * Operations:
 * 1. Add a new ticket reservation at the end of the circular list
 * 2. Remove a ticket by Ticket ID
 * 3. Display current tickets in the list
 * 4. Search for a ticket by Customer Name or Movie Name
 * 5. Calculate total number of booked tickets
 */
public class Main {

    static class TicketNode {
        int ticketId;
        String customerName;
        String movieName;
        String seatNumber;
        String bookingTime;
        TicketNode next;

        TicketNode(int ticketId, String customerName, String movieName, String seatNumber, String bookingTime) {
            this.ticketId = ticketId;
            this.customerName = customerName;
            this.movieName = movieName;
            this.seatNumber = seatNumber;
            this.bookingTime = bookingTime;
        }

        @Override
        public String toString() {
            return String.format("Ticket #%d | %s | Movie: %s | Seat: %s | Time: %s",
                    ticketId, customerName, movieName, seatNumber, bookingTime);
        }
    }

    static class CircularTicketSystem {
        private TicketNode head;
        private TicketNode tail;
        private int totalTickets;

        public void addTicket(int id, String customer, String movie, String seat, String time) {
            TicketNode node = new TicketNode(id, customer, movie, seat, time);
            if (head == null) {
                head = tail = node;
                node.next = head;
            } else {
                tail.next = node;
                tail = node;
                tail.next = head;
            }
            totalTickets++;
        }

        public boolean removeByTicketId(int ticketId) {
            if (head == null) return false;
            TicketNode curr = head;
            TicketNode prev = tail;
            for (int i = 0; i < totalTickets; i++) {
                if (curr.ticketId == ticketId) {
                    if (totalTickets == 1) {
                        head = tail = null;
                    } else {
                        prev.next = curr.next;
                        if (curr == head) head = curr.next;
                        if (curr == tail) tail = prev;
                    }
                    curr.next = null;
                    totalTickets--;
                    return true;
                }
                prev = curr;
                curr = curr.next;
            }
            return false;
        }

        public void displayTickets() {
            if (head == null) {
                System.out.println("  [No booked tickets]");
                return;
            }
            TicketNode curr = head;
            do {
                System.out.println("  " + curr);
                curr = curr.next;
            } while (curr != head);
        }

        public void searchByCustomerOrMovie(String query) {
            System.out.println("  Search results for '" + query + "':");
            if (head == null) {
                System.out.println("    [None found]");
                return;
            }
            TicketNode curr = head;
            boolean found = false;
            do {
                if (curr.customerName.equalsIgnoreCase(query) || curr.movieName.equalsIgnoreCase(query)) {
                    System.out.println("    " + curr);
                    found = true;
                }
                curr = curr.next;
            } while (curr != head);
            if (!found) System.out.println("    [None found]");
        }

        public int getTotalBookedTickets() {
            return totalTickets;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 9. Circular Linked List: Online Ticket Reservation System ===");
        CircularTicketSystem system = new CircularTicketSystem();

        system.addTicket(501, "Alice", "Inception", "A1", "18:30");
        system.addTicket(502, "Bob", "Interstellar", "B4", "19:00");
        system.addTicket(503, "Charlie", "Inception", "A2", "18:35");

        System.out.println("Booked Tickets (" + system.getTotalBookedTickets() + " total):");
        system.displayTickets();

        System.out.println();
        system.searchByCustomerOrMovie("Inception");
        system.searchByCustomerOrMovie("Bob");

        system.removeByTicketId(502);
        System.out.println("\nAfter cancelling Ticket #502 (" + system.getTotalBookedTickets() + " total):");
        system.displayTickets();
    }
}
