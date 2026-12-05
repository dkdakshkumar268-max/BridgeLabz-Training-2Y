import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

/**
 * Prblm-1: Implement a Queue Using Stacks
 * Uses two stacks (inbox for enqueue, outbox for dequeue) for amortized O(1) operations.
 */
public class Main {

    static class QueueUsingStacks<T> {
        private final Deque<T> enqueueStack = new ArrayDeque<>();
        private final Deque<T> dequeueStack = new ArrayDeque<>();

        public void enqueue(T item) {
            enqueueStack.push(item);
        }

        public T dequeue() {
            shiftStacks();
            if (dequeueStack.isEmpty()) {
                throw new NoSuchElementException("Queue is empty");
            }
            return dequeueStack.pop();
        }

        public T peek() {
            shiftStacks();
            if (dequeueStack.isEmpty()) {
                throw new NoSuchElementException("Queue is empty");
            }
            return dequeueStack.peek();
        }

        public boolean isEmpty() {
            return enqueueStack.isEmpty() && dequeueStack.isEmpty();
        }

        private void shiftStacks() {
            if (dequeueStack.isEmpty()) {
                while (!enqueueStack.isEmpty()) {
                    dequeueStack.push(enqueueStack.pop());
                }
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Prblm-1: Implement a Queue Using Stacks ===");
        QueueUsingStacks<Integer> queue = new QueueUsingStacks<>();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Peek: " + queue.peek());
        System.out.println("Dequeue: " + queue.dequeue());
        queue.enqueue(40);
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Is Empty: " + queue.isEmpty());
    }
}
