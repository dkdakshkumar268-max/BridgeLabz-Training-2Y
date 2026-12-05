import java.util.Objects;

/**
 * Prblm-9 (Hash Map 4): Implement a Custom Hash Map
 * Implements put (insert/update), get (retrieve), and remove (delete)
 * using an array of linked lists (separate chaining) with dynamic resizing.
 */
public class Main {

    static class CustomHashMap<K, V> {
        static class Entry<K, V> {
            final K key;
            V value;
            Entry<K, V> next;

            Entry(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private Entry<K, V>[] buckets;
        private int capacity = 16;
        private int size = 0;
        private static final double LOAD_FACTOR = 0.75;

        @SuppressWarnings("unchecked")
        public CustomHashMap() {
            buckets = new Entry[capacity];
        }

        private int getBucketIndex(K key) {
            return (key == null) ? 0 : Math.abs(key.hashCode()) % capacity;
        }

        public void put(K key, V value) {
            int idx = getBucketIndex(key);
            Entry<K, V> curr = buckets[idx];
            while (curr != null) {
                if (Objects.equals(curr.key, key)) {
                    curr.value = value;
                    return;
                }
                curr = curr.next;
            }
            Entry<K, V> newEntry = new Entry<>(key, value);
            newEntry.next = buckets[idx];
            buckets[idx] = newEntry;
            size++;

            if ((double) size / capacity >= LOAD_FACTOR) {
                resize();
            }
        }

        public V get(K key) {
            int idx = getBucketIndex(key);
            Entry<K, V> curr = buckets[idx];
            while (curr != null) {
                if (Objects.equals(curr.key, key)) {
                    return curr.value;
                }
                curr = curr.next;
            }
            return null;
        }

        public V remove(K key) {
            int idx = getBucketIndex(key);
            Entry<K, V> curr = buckets[idx];
            Entry<K, V> prev = null;
            while (curr != null) {
                if (Objects.equals(curr.key, key)) {
                    if (prev == null) {
                        buckets[idx] = curr.next;
                    } else {
                        prev.next = curr.next;
                    }
                    curr.next = null;
                    size--;
                    return curr.value;
                }
                prev = curr;
                curr = curr.next;
            }
            return null;
        }

        public int size() {
            return size;
        }

        @SuppressWarnings("unchecked")
        private void resize() {
            Entry<K, V>[] oldBuckets = buckets;
            capacity *= 2;
            buckets = new Entry[capacity];
            size = 0;

            for (Entry<K, V> head : oldBuckets) {
                while (head != null) {
                    put(head.key, head.value);
                    head = head.next;
                }
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Prblm-9: Implement a Custom Hash Map ===");
        CustomHashMap<String, Integer> map = new CustomHashMap<>();
        map.put("Alice", 95);
        map.put("Bob", 88);
        map.put("Charlie", 92);
        map.put("Alice", 99); // update

        System.out.println("Alice: " + map.get("Alice"));
        System.out.println("Bob: " + map.get("Bob"));
        System.out.println("Size: " + map.size());

        System.out.println("Removed Bob: " + map.remove("Bob"));
        System.out.println("Bob after remove: " + map.get("Bob"));
        System.out.println("Size after remove: " + map.size());
    }
}
