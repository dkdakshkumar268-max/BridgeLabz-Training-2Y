/**
 * 1. Singly Linked List: Student Record Management
 * Operations:
 * 1. Add student at beginning, end, or specific position (1-based)
 * 2. Delete student by Roll Number
 * 3. Search student by Roll Number
 * 4. Display all student records
 * 5. Update student's grade by Roll Number
 */
public class Main {

    static class StudentNode {
        int rollNumber;
        String name;
        int age;
        String grade;
        StudentNode next;

        StudentNode(int rollNumber, String name, int age, String grade) {
            this.rollNumber = rollNumber;
            this.name = name;
            this.age = age;
            this.grade = grade;
            this.next = null;
        }

        @Override
        public String toString() {
            return String.format("Roll: %d | Name: %s | Age: %d | Grade: %s", rollNumber, name, age, grade);
        }
    }

    static class StudentLinkedList {
        private StudentNode head;
        private StudentNode tail;
        private int size;

        public void addAtBeginning(int roll, String name, int age, String grade) {
            StudentNode newNode = new StudentNode(roll, name, age, grade);
            if (head == null) {
                head = tail = newNode;
            } else {
                newNode.next = head;
                head = newNode;
            }
            size++;
        }

        public void addAtEnd(int roll, String name, int age, String grade) {
            StudentNode newNode = new StudentNode(roll, name, age, grade);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
            size++;
        }

        public void addAtPosition(int position, int roll, String name, int age, String grade) {
            if (position <= 1) {
                addAtBeginning(roll, name, age, grade);
                return;
            }
            if (position > size) {
                addAtEnd(roll, name, age, grade);
                return;
            }
            StudentNode newNode = new StudentNode(roll, name, age, grade);
            StudentNode prev = head;
            for (int i = 1; i < position - 1; i++) {
                prev = prev.next;
            }
            newNode.next = prev.next;
            prev.next = newNode;
            size++;
        }

        public boolean deleteByRollNumber(int roll) {
            if (head == null) return false;

            if (head.rollNumber == roll) {
                StudentNode removed = head;
                head = head.next;
                if (head == null) tail = null;
                removed.next = null;
                size--;
                return true;
            }

            StudentNode prev = head;
            StudentNode curr = head.next;
            while (curr != null && curr.rollNumber != roll) {
                prev = curr;
                curr = curr.next;
            }
            if (curr == null) return false;

            prev.next = curr.next;
            if (curr == tail) tail = prev;
            curr.next = null;
            size--;
            return true;
        }

        public StudentNode searchByRollNumber(int roll) {
            StudentNode curr = head;
            while (curr != null) {
                if (curr.rollNumber == roll) return curr;
                curr = curr.next;
            }
            return null;
        }

        public boolean updateGrade(int roll, String newGrade) {
            StudentNode student = searchByRollNumber(roll);
            if (student == null) return false;
            student.grade = newGrade;
            return true;
        }

        public void displayAll() {
            if (head == null) {
                System.out.println("  [No student records]");
                return;
            }
            StudentNode curr = head;
            while (curr != null) {
                System.out.println("  " + curr);
                curr = curr.next;
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Singly Linked List: Student Record Management ===");
        StudentLinkedList list = new StudentLinkedList();

        list.addAtEnd(101, "Alice", 20, "A");
        list.addAtEnd(103, "Charlie", 21, "B");
        list.addAtBeginning(100, "Zara", 19, "A+");
        list.addAtPosition(3, 102, "Bob", 20, "B+");

        System.out.println("All Students:");
        list.displayAll();

        System.out.println("\nSearch Roll 102: " + list.searchByRollNumber(102));
        list.updateGrade(102, "A");
        System.out.println("After updating Roll 102 grade to A:");
        list.displayAll();

        list.deleteByRollNumber(101);
        System.out.println("\nAfter deleting Roll 101:");
        list.displayAll();
    }
}
