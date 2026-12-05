/**
 * 4. Singly Linked List: Inventory Management System
 * Operations:
 * 1. Add item at beginning, end, or specific position
 * 2. Remove item by Item ID
 * 3. Update quantity of an item by Item ID
 * 4. Search item by Item ID or Item Name
 * 5. Calculate total inventory value (Sum of Price * Quantity)
 * 6. Sort inventory using Merge Sort by Item Name or Price (asc/desc)
 */
public class Main {

    static class ItemNode {
        int itemId;
        String itemName;
        int quantity;
        double price;
        ItemNode next;

        ItemNode(int itemId, String itemName, int quantity, double price) {
            this.itemId = itemId;
            this.itemName = itemName;
            this.quantity = quantity;
            this.price = price;
        }

        @Override
        public String toString() {
            return String.format("ID: %d | %s | Qty: %d | Price: $%.2f", itemId, itemName, quantity, price);
        }
    }

    static class InventoryLinkedList {
        private ItemNode head;
        private ItemNode tail;
        private int size;

        public void addAtBeginning(int id, String name, int qty, double price) {
            ItemNode node = new ItemNode(id, name, qty, price);
            if (head == null) {
                head = tail = node;
            } else {
                node.next = head;
                head = node;
            }
            size++;
        }

        public void addAtEnd(int id, String name, int qty, double price) {
            ItemNode node = new ItemNode(id, name, qty, price);
            if (head == null) {
                head = tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
            size++;
        }

        public void addAtPosition(int position, int id, String name, int qty, double price) {
            if (position <= 1) {
                addAtBeginning(id, name, qty, price);
                return;
            }
            if (position > size) {
                addAtEnd(id, name, qty, price);
                return;
            }
            ItemNode node = new ItemNode(id, name, qty, price);
            ItemNode prev = head;
            for (int i = 1; i < position - 1; i++) {
                prev = prev.next;
            }
            node.next = prev.next;
            prev.next = node;
            size++;
        }

        public boolean removeById(int id) {
            if (head == null) return false;
            if (head.itemId == id) {
                ItemNode removed = head;
                head = head.next;
                if (head == null) tail = null;
                removed.next = null;
                size--;
                return true;
            }
            ItemNode prev = head;
            ItemNode curr = head.next;
            while (curr != null && curr.itemId != id) {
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

        public boolean updateQuantity(int id, int newQty) {
            ItemNode node = searchById(id);
            if (node == null) return false;
            node.quantity = newQty;
            return true;
        }

        public ItemNode searchById(int id) {
            ItemNode curr = head;
            while (curr != null) {
                if (curr.itemId == id) return curr;
                curr = curr.next;
            }
            return null;
        }

        public ItemNode searchByName(String name) {
            ItemNode curr = head;
            while (curr != null) {
                if (curr.itemName.equalsIgnoreCase(name)) return curr;
                curr = curr.next;
            }
            return null;
        }

        public double calculateTotalValue() {
            double total = 0.0;
            ItemNode curr = head;
            while (curr != null) {
                total += curr.price * curr.quantity;
                curr = curr.next;
            }
            return total;
        }

        public void sort(boolean byName, boolean ascending) {
            head = mergeSort(head, byName, ascending);
            // Update tail pointer
            tail = head;
            while (tail != null && tail.next != null) {
                tail = tail.next;
            }
        }

        private ItemNode mergeSort(ItemNode node, boolean byName, boolean ascending) {
            if (node == null || node.next == null) return node;
            ItemNode mid = getMiddle(node);
            ItemNode rightHalf = mid.next;
            mid.next = null;

            ItemNode left = mergeSort(node, byName, ascending);
            ItemNode right = mergeSort(rightHalf, byName, ascending);
            return merge(left, right, byName, ascending);
        }

        private ItemNode getMiddle(ItemNode node) {
            ItemNode slow = node;
            ItemNode fast = node.next;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
            return slow;
        }

        private ItemNode merge(ItemNode a, ItemNode b, boolean byName, boolean ascending) {
            ItemNode dummy = new ItemNode(0, "", 0, 0);
            ItemNode curr = dummy;
            while (a != null && b != null) {
                int cmp = byName
                        ? a.itemName.compareToIgnoreCase(b.itemName)
                        : Double.compare(a.price, b.price);
                boolean takeA = ascending ? (cmp <= 0) : (cmp >= 0);
                if (takeA) {
                    curr.next = a;
                    a = a.next;
                } else {
                    curr.next = b;
                    b = b.next;
                }
                curr = curr.next;
            }
            curr.next = (a != null) ? a : b;
            return dummy.next;
        }

        public void displayAll() {
            if (head == null) {
                System.out.println("  [Empty inventory]");
                return;
            }
            ItemNode curr = head;
            while (curr != null) {
                System.out.println("  " + curr);
                curr = curr.next;
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 4. Singly Linked List: Inventory Management System ===");
        InventoryLinkedList inv = new InventoryLinkedList();

        inv.addAtEnd(1, "Laptop", 5, 950.00);
        inv.addAtEnd(2, "Mouse", 25, 20.00);
        inv.addAtBeginning(3, "Keyboard", 15, 45.00);
        inv.addAtPosition(2, 4, "Monitor", 8, 220.00);

        System.out.println("Initial Inventory:");
        inv.displayAll();
        System.out.printf("Total Inventory Value: $%.2f%n", inv.calculateTotalValue());

        inv.updateQuantity(2, 30);
        System.out.println("\nSearch 'Monitor': " + inv.searchByName("Monitor"));

        inv.sort(true, true);
        System.out.println("\nSorted by Item Name (Ascending):");
        inv.displayAll();

        inv.sort(false, false);
        System.out.println("\nSorted by Price (Descending):");
        inv.displayAll();

        inv.removeById(3);
        System.out.println("\nAfter removing ID 3:");
        inv.displayAll();
    }
}
