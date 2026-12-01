package library;

/**
 * Task 5: Book Reservation Waitlist implemented as a Linked List Queue (FIFO).
 */
public class ReservationQueue {

    private static class QueueNode {
        String studentName;
        QueueNode next;

        QueueNode(String studentName) {
            this.studentName = studentName;
            this.next = null;
        }
    }

    private QueueNode front;
    private QueueNode rear;

    public ReservationQueue() {
        this.front = null;
        this.rear = null;
    }

    /**
     * Enqueue a student at the rear of the waitlist in O(1) time.
     *
     * @param studentName name of the student joining the waitlist
     */
    public void joinWaitlist(String studentName) {
        QueueNode newNode = new QueueNode(studentName);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    /**
     * Dequeue and return the student at the front of the waitlist in O(1) time.
     *
     * @return student name, or null if the waitlist is empty
     */
    public String allocateBook() {
        if (front == null) {
            return null;
        }
        String student = front.studentName;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return student;
    }

    /**
     * Print all students currently waiting from front to rear.
     */
    public void displayWaitlist() {
        StringBuilder sb = new StringBuilder("Current Waitlist: ");
        if (front == null) {
            sb.append("(empty)");
        } else {
            QueueNode current = front;
            while (current != null) {
                sb.append(current.studentName);
                if (current.next != null) {
                    sb.append(" -> ");
                }
                current = current.next;
            }
        }
        System.out.println(sb.toString());
    }
}
