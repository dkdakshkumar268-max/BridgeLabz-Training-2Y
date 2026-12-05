/**
 * 3. Circular Linked List: Task Scheduler
 * Operations:
 * 1. Add task at beginning, end, or specific position
 * 2. Remove task by Task ID
 * 3. View current task and move to next task
 * 4. Display all tasks starting from head
 * 5. Search task by Priority
 */
public class Main {

    static class TaskNode {
        int taskId;
        String taskName;
        int priority;
        String dueDate;
        TaskNode next;

        TaskNode(int taskId, String taskName, int priority, String dueDate) {
            this.taskId = taskId;
            this.taskName = taskName;
            this.priority = priority;
            this.dueDate = dueDate;
        }

        @Override
        public String toString() {
            return String.format("ID: %d | %s | Priority: %d | Due: %s", taskId, taskName, priority, dueDate);
        }
    }

    static class CircularTaskScheduler {
        private TaskNode head;
        private TaskNode tail;
        private TaskNode currentTask;
        private int size;

        public void addAtBeginning(int id, String name, int priority, String dueDate) {
            TaskNode newNode = new TaskNode(id, name, priority, dueDate);
            if (head == null) {
                head = tail = newNode;
                newNode.next = head;
                currentTask = head;
            } else {
                newNode.next = head;
                head = newNode;
                tail.next = head;
            }
            size++;
        }

        public void addAtEnd(int id, String name, int priority, String dueDate) {
            TaskNode newNode = new TaskNode(id, name, priority, dueDate);
            if (head == null) {
                head = tail = newNode;
                newNode.next = head;
                currentTask = head;
            } else {
                tail.next = newNode;
                tail = newNode;
                tail.next = head;
            }
            size++;
        }

        public void addAtPosition(int position, int id, String name, int priority, String dueDate) {
            if (position <= 1 || head == null) {
                addAtBeginning(id, name, priority, dueDate);
                return;
            }
            if (position > size) {
                addAtEnd(id, name, priority, dueDate);
                return;
            }
            TaskNode newNode = new TaskNode(id, name, priority, dueDate);
            TaskNode curr = head;
            for (int i = 1; i < position - 1; i++) {
                curr = curr.next;
            }
            newNode.next = curr.next;
            curr.next = newNode;
            size++;
        }

        public boolean removeByTaskId(int taskId) {
            if (head == null) return false;

            TaskNode curr = head;
            TaskNode prev = tail;
            for (int i = 0; i < size; i++) {
                if (curr.taskId == taskId) {
                    if (size == 1) {
                        head = tail = currentTask = null;
                    } else {
                        prev.next = curr.next;
                        if (curr == head) head = curr.next;
                        if (curr == tail) tail = prev;
                        if (curr == currentTask) currentTask = curr.next;
                    }
                    curr.next = null;
                    size--;
                    return true;
                }
                prev = curr;
                curr = curr.next;
            }
            return false;
        }

        public TaskNode viewAndAdvanceCurrentTask() {
            if (currentTask == null) return null;
            TaskNode viewed = currentTask;
            currentTask = currentTask.next;
            return viewed;
        }

        public void displayAll() {
            if (head == null) {
                System.out.println("  [No tasks]");
                return;
            }
            TaskNode curr = head;
            do {
                System.out.println("  " + curr);
                curr = curr.next;
            } while (curr != head);
        }

        public void searchByPriority(int priority) {
            System.out.println("  Tasks with Priority " + priority + ":");
            if (head == null) {
                System.out.println("    [None found]");
                return;
            }
            TaskNode curr = head;
            boolean found = false;
            do {
                if (curr.priority == priority) {
                    System.out.println("    " + curr);
                    found = true;
                }
                curr = curr.next;
            } while (curr != head);
            if (!found) System.out.println("    [None found]");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 3. Circular Linked List: Task Scheduler ===");
        CircularTaskScheduler scheduler = new CircularTaskScheduler();

        scheduler.addAtEnd(1, "Design DB", 1, "2026-12-10");
        scheduler.addAtEnd(3, "Write Tests", 2, "2026-12-12");
        scheduler.addAtBeginning(0, "Setup Repo", 1, "2026-12-06");
        scheduler.addAtPosition(3, 2, "Implement API", 1, "2026-12-11");

        System.out.println("All Tasks:");
        scheduler.displayAll();

        System.out.println("\nCycling through current tasks:");
        for (int i = 0; i < 5; i++) {
            System.out.println("  Executing -> " + scheduler.viewAndAdvanceCurrentTask());
        }

        System.out.println();
        scheduler.searchByPriority(1);

        scheduler.removeByTaskId(2);
        System.out.println("\nAfter removing Task ID 2:");
        scheduler.displayAll();
    }
}
