/**
 * 8. Doubly Linked List: Undo/Redo Functionality for Text Editor
 * Operations:
 * 1. Add a new text state at the end (clearing any forward redo history)
 * 2. Undo (revert to previous state)
 * 3. Redo (revert back to next state after undo)
 * 4. Display current state of the text
 * 5. Limit undo/redo history to a fixed size (e.g., last 10 states)
 */
public class Main {

    static class StateNode {
        String text;
        StateNode prev;
        StateNode next;

        StateNode(String text) {
            this.text = text;
        }
    }

    static class TextEditorHistory {
        private StateNode head;
        private StateNode tail;
        private StateNode current;
        private int size;
        private final int maxHistory;

        public TextEditorHistory(int maxHistory) {
            this.maxHistory = maxHistory;
        }

        public void addState(String newText) {
            StateNode newNode = new StateNode(newText);

            if (head == null) {
                head = tail = current = newNode;
                size = 1;
                return;
            }

            // Discard any redo states ahead of current
            if (current.next != null) {
                StateNode discard = current.next;
                while (discard != null) {
                    StateNode next = discard.next;
                    discard.prev = null;
                    discard.next = null;
                    size--;
                    discard = next;
                }
                current.next = null;
                tail = current;
            }

            // Append new state
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
            current = newNode;
            size++;

            // Enforce fixed history limit
            while (size > maxHistory) {
                StateNode oldest = head;
                head = head.next;
                if (head != null) head.prev = null;
                oldest.next = null;
                size--;
            }
        }

        public boolean undo() {
            if (current == null || current.prev == null) {
                System.out.println("  [Nothing to undo]");
                return false;
            }
            current = current.prev;
            return true;
        }

        public boolean redo() {
            if (current == null || current.next == null) {
                System.out.println("  [Nothing to redo]");
                return false;
            }
            current = current.next;
            return true;
        }

        public void displayCurrentState() {
            System.out.println("  Current Text: \"" + (current != null ? current.text : "") + "\"");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 8. Doubly Linked List: Undo/Redo Text Editor (Max History = 10) ===");
        TextEditorHistory editor = new TextEditorHistory(10);

        editor.addState("");
        editor.addState("Hello");
        editor.addState("Hello World");
        editor.addState("Hello World!");
        editor.displayCurrentState();

        System.out.println("\nUndo x2:");
        editor.undo();
        editor.undo();
        editor.displayCurrentState();

        System.out.println("\nRedo x1:");
        editor.redo();
        editor.displayCurrentState();

        System.out.println("\nType new text (clears redo branch):");
        editor.addState("Hello Java!");
        editor.displayCurrentState();
        editor.redo(); // should say nothing to redo
    }
}
