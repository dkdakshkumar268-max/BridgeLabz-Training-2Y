import java.util.ArrayList;
import java.util.List;

/**
 * 7. Singly Linked List: Social Media Friend Connections
 * Operations:
 * 1. Add a friend connection between two users
 * 2. Remove a friend connection
 * 3. Find mutual friends between two users
 * 4. Display all friends of a specific user
 * 5. Search for a user by Name or User ID
 * 6. Count the number of friends for each user
 */
public class Main {

    static class UserNode {
        int userId;
        String name;
        int age;
        List<Integer> friendIds;
        UserNode next;

        UserNode(int userId, String name, int age) {
            this.userId = userId;
            this.name = name;
            this.age = age;
            this.friendIds = new ArrayList<>();
        }

        @Override
        public String toString() {
            return String.format("ID: %d | %s (Age %d) | Friends: %s", userId, name, age, friendIds);
        }
    }

    static class SocialMediaNetwork {
        private UserNode head;
        private UserNode tail;

        public void addUser(int userId, String name, int age) {
            UserNode node = new UserNode(userId, name, age);
            if (head == null) {
                head = tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
        }

        public UserNode searchById(int userId) {
            UserNode curr = head;
            while (curr != null) {
                if (curr.userId == userId) return curr;
                curr = curr.next;
            }
            return null;
        }

        public UserNode searchByName(String name) {
            UserNode curr = head;
            while (curr != null) {
                if (curr.name.equalsIgnoreCase(name)) return curr;
                curr = curr.next;
            }
            return null;
        }

        public boolean addFriendConnection(int userId1, int userId2) {
            if (userId1 == userId2) return false;
            UserNode u1 = searchById(userId1);
            UserNode u2 = searchById(userId2);
            if (u1 == null || u2 == null) return false;

            if (!u1.friendIds.contains(userId2)) u1.friendIds.add(userId2);
            if (!u2.friendIds.contains(userId1)) u2.friendIds.add(userId1);
            return true;
        }

        public boolean removeFriendConnection(int userId1, int userId2) {
            UserNode u1 = searchById(userId1);
            UserNode u2 = searchById(userId2);
            if (u1 == null || u2 == null) return false;

            u1.friendIds.remove(Integer.valueOf(userId2));
            u2.friendIds.remove(Integer.valueOf(userId1));
            return true;
        }

        public List<UserNode> findMutualFriends(int userId1, int userId2) {
            List<UserNode> mutuals = new ArrayList<>();
            UserNode u1 = searchById(userId1);
            UserNode u2 = searchById(userId2);
            if (u1 == null || u2 == null) return mutuals;

            for (int fid : u1.friendIds) {
                if (u2.friendIds.contains(fid)) {
                    UserNode friend = searchById(fid);
                    if (friend != null) mutuals.add(friend);
                }
            }
            return mutuals;
        }

        public void displayFriends(int userId) {
            UserNode user = searchById(userId);
            if (user == null) {
                System.out.println("  User not found.");
                return;
            }
            System.out.println("  Friends of " + user.name + ":");
            for (int fid : user.friendIds) {
                UserNode f = searchById(fid);
                if (f != null) {
                    System.out.println("    - " + f.name + " (ID: " + f.userId + ")");
                }
            }
        }

        public void countFriendsForAll() {
            System.out.println("  Friend Counts:");
            UserNode curr = head;
            while (curr != null) {
                System.out.println("    " + curr.name + " (ID: " + curr.userId + "): " + curr.friendIds.size() + " friend(s)");
                curr = curr.next;
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 7. Singly Linked List: Social Media Friend Connections ===");
        SocialMediaNetwork network = new SocialMediaNetwork();

        network.addUser(1, "Alice", 22);
        network.addUser(2, "Bob", 23);
        network.addUser(3, "Charlie", 21);
        network.addUser(4, "Diana", 24);

        network.addFriendConnection(1, 2);
        network.addFriendConnection(1, 3);
        network.addFriendConnection(2, 3);
        network.addFriendConnection(3, 4);

        network.displayFriends(1);
        System.out.println("\nMutual friends between Alice (1) and Bob (2):");
        for (UserNode m : network.findMutualFriends(1, 2)) {
            System.out.println("    - " + m.name);
        }

        System.out.println("\nSearch by Name 'Diana': " + network.searchByName("Diana"));
        network.countFriendsForAll();

        network.removeFriendConnection(1, 2);
        System.out.println("\nAfter removing connection between Alice and Bob:");
        network.countFriendsForAll();
    }
}
