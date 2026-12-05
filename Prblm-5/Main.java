/**
 * Prblm-5: Circular Tour Problem (Gas Station)
 * Finds the starting petrol pump index to complete a circular tour in O(n) time.
 */
public class Main {

    public static int findStartingPump(int[] petrol, int[] distance) {
        int totalSurplus = 0;
        int currentSurplus = 0;
        int startIndex = 0;

        for (int i = 0; i < petrol.length; i++) {
            int diff = petrol[i] - distance[i];
            totalSurplus += diff;
            currentSurplus += diff;

            if (currentSurplus < 0) {
                startIndex = i + 1;
                currentSurplus = 0;
            }
        }
        return (totalSurplus >= 0) ? startIndex : -1;
    }

    public static void main(String[] args) {
        System.out.println("=== Prblm-5: Circular Tour Problem ===");
        int[] petrol = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};
        int start = findStartingPump(petrol, distance);
        System.out.println("Starting Petrol Pump Index: " + start);
    }
}
