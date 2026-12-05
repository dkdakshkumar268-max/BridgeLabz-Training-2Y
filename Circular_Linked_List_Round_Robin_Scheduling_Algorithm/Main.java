import java.util.ArrayList;
import java.util.List;

/**
 * 6. Circular Linked List: Round Robin Scheduling Algorithm
 * Operations:
 * 1. Add a new process at the end of the circular list
 * 2. Remove a process by Process ID after its execution
 * 3. Simulate round-robin scheduling with fixed time quantum
 * 4. Display list of processes in circular queue after each round
 * 5. Calculate and display average waiting time and turn-around time
 */
public class Main {

    static class ProcessNode {
        int processId;
        int burstTime;
        int remainingTime;
        int priority;
        int completionTime;
        ProcessNode next;

        ProcessNode(int processId, int burstTime, int priority) {
            this.processId = processId;
            this.burstTime = burstTime;
            this.remainingTime = burstTime;
            this.priority = priority;
        }

        @Override
        public String toString() {
            return String.format("P%d(rem=%d, prio=%d)", processId, remainingTime, priority);
        }
    }

    static class RoundRobinScheduler {
        private ProcessNode head;
        private ProcessNode tail;
        private int size;

        public void addProcess(int pid, int burstTime, int priority) {
            ProcessNode node = new ProcessNode(pid, burstTime, priority);
            if (head == null) {
                head = tail = node;
                node.next = head;
            } else {
                tail.next = node;
                tail = node;
                tail.next = head;
            }
            size++;
        }

        public boolean removeProcess(int pid) {
            if (head == null) return false;
            ProcessNode curr = head;
            ProcessNode prev = tail;
            for (int i = 0; i < size; i++) {
                if (curr.processId == pid) {
                    if (size == 1) {
                        head = tail = null;
                    } else {
                        prev.next = curr.next;
                        if (curr == head) head = curr.next;
                        if (curr == tail) tail = prev;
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

        public void displayQueue() {
            if (head == null) {
                System.out.println("  Queue: [Empty]");
                return;
            }
            StringBuilder sb = new StringBuilder("  Queue: ");
            ProcessNode curr = head;
            do {
                sb.append(curr).append(" -> ");
                curr = curr.next;
            } while (curr != head);
            sb.append("(back to P").append(head.processId).append(")");
            System.out.println(sb);
        }

        public void simulate(int timeQuantum) {
            if (head == null) return;

            List<ProcessNode> completed = new ArrayList<>();
            int currentTime = 0;
            int round = 1;
            ProcessNode curr = head;

            while (size > 0) {
                System.out.println("\n--- Round " + round + " (Quantum = " + timeQuantum + ") ---");
                int stepsInRound = size;
                for (int i = 0; i < stepsInRound && size > 0; i++) {
                    ProcessNode nextNode = curr.next;
                    int execTime = Math.min(timeQuantum, curr.remainingTime);
                    curr.remainingTime -= execTime;
                    currentTime += execTime;

                    System.out.println("  Executed P" + curr.processId + " for " + execTime
                            + " units (t=" + currentTime + ")");

                    if (curr.remainingTime == 0) {
                        curr.completionTime = currentTime;
                        completed.add(curr);
                        int finishedPid = curr.processId;
                        removeProcess(finishedPid);
                        System.out.println("  -> P" + finishedPid + " completed at t=" + currentTime);
                    }
                    curr = (size > 0) ? nextNode : null;
                    if (curr == null && size > 0) curr = head;
                }
                displayQueue();
                round++;
            }

            double totalWait = 0;
            double totalTurnaround = 0;
            System.out.println("\n=== Summary ===");
            for (ProcessNode p : completed) {
                int turnaround = p.completionTime; // arrival time = 0
                int waiting = turnaround - p.burstTime;
                totalTurnaround += turnaround;
                totalWait += waiting;
                System.out.printf("  P%d | Burst: %d | Turnaround: %d | Waiting: %d%n",
                        p.processId, p.burstTime, turnaround, waiting);
            }
            System.out.printf("Average Waiting Time: %.2f%n", totalWait / completed.size());
            System.out.printf("Average Turn-Around Time: %.2f%n", totalTurnaround / completed.size());
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 6. Circular Linked List: Round Robin Scheduling Algorithm ===");
        RoundRobinScheduler scheduler = new RoundRobinScheduler();
        scheduler.addProcess(1, 10, 1);
        scheduler.addProcess(2, 4, 2);
        scheduler.addProcess(3, 6, 1);

        System.out.println("Initial Processes:");
        scheduler.displayQueue();
        scheduler.simulate(4);
    }
}
