
package OperatingSystemsAlgorithmsSimulator;
import java.util.Scanner;


public class DiskScheduling {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the total number of cylinders: ");
        int cylinders = scanner.nextInt();

        System.out.print("Enter the current head position: ");
        int head = scanner.nextInt();

        System.out.print("Enter the head direction (1 for up, -1 for down): ");
        int direction = scanner.nextInt();

        System.out.print("Enter the number of requests: ");
        int queueLength = scanner.nextInt();

        int[] requests = new int[queueLength];
        System.out.println("Enter the request queue (all values must be smaller than " + cylinders + "): ");
        for (int i = 0; i < queueLength; i++) {
            while (true) {
                int request = scanner.nextInt();
                if (request >= 0 && request < cylinders) {
                    requests[i] = request;
                    break;
                } else {
                    System.out.print("Invalid request! Enter a value between 0 and " + (cylinders - 1) + ": ");
                }
            }
        }

        System.out.println("\n--- First-Come-First-Served (FCFS) ---");
        int fcfsTotal = simulateFCFS(requests, head);

        System.out.println("\n--- Shortest Seek Time First (SSTF) ---");
        int sstfTotal = simulateSSTF(requests, head);

        System.out.println("\n--- SCAN ---");
        int scanTotal = simulateSCAN(requests, head, cylinders, direction);

        compareAlgorithms(fcfsTotal, sstfTotal, scanTotal);
    }

    private static int simulateFCFS(int[] requests, int head) {
        int totalDistance = 0;
        int currentHead = head;

        System.out.print("Head movement: " + head);
        for (int request : requests) {
            totalDistance += Math.abs(request - currentHead);
            currentHead = request;
            System.out.print(" -> " + request);
        }
        System.out.println("\nTotal seek distance: " + totalDistance);
        return totalDistance;
    }

    private static int simulateSSTF(int[] requests, int head) {
        boolean[] visited = new boolean[requests.length];
        int totalDistance = 0;
        int currentHead = head;

        System.out.print("Head movement: " + head);
        for (int i = 0; i < requests.length; i++) {
            int closest = -1;
            int minDistance = Integer.MAX_VALUE;

            for (int j = 0; j < requests.length; j++) {
                if (!visited[j] && Math.abs(requests[j] - currentHead) < minDistance) {
                    minDistance = Math.abs(requests[j] - currentHead);
                    closest = j;
                }
            }

            if (closest != -1) {
                visited[closest] = true;
                totalDistance += Math.abs(requests[closest] - currentHead);
                currentHead = requests[closest];
                System.out.print(" -> " + requests[closest]);
            }
        }
        System.out.println("\nTotal seek distance: " + totalDistance);
        return totalDistance;
    }

    private static int simulateSCAN(int[] requests, int head, int cylinders, int direction) {
        int[] left = new int[requests.length + 1];
        int[] right = new int[requests.length + 1];
        int leftCount = 0, rightCount = 0;

        for (int request : requests) {
            if (request < head) left[leftCount++] = request;
            else right[rightCount++] = request;
        }

        if (direction == -1) left[leftCount++] = 0;
        else right[rightCount++] = cylinders - 1;

        sort(left, leftCount, true);
        sort(right, rightCount, false);

        int totalDistance = 0;
        int currentHead = head;

        System.out.print("Head movement: " + head);
        if (direction == -1) {
            for (int i = 0; i < leftCount; i++) {
                totalDistance += Math.abs(left[i] - currentHead);
                currentHead = left[i];
                System.out.print(" -> " + left[i]);
            }
            for (int i = 0; i < rightCount; i++) {
                totalDistance += Math.abs(right[i] - currentHead);
                currentHead = right[i];
                System.out.print(" -> " + right[i]);
            }
        } else {
            for (int i = 0; i < rightCount; i++) {
                totalDistance += Math.abs(right[i] - currentHead);
                currentHead = right[i];
                System.out.print(" -> " + right[i]);
            }
            for (int i = 0; i < leftCount; i++) {
                totalDistance += Math.abs(left[i] - currentHead);
                currentHead = left[i];
                System.out.print(" -> " + left[i]);
            }
        }
        System.out.println("\nTotal seek distance: " + totalDistance);
        return totalDistance;
    }

    private static void sort(int[] array, int count, boolean descending) {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if ((descending && array[j] < array[j + 1]) || (!descending && array[j] > array[j + 1])) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    private static void compareAlgorithms(int fcfs, int sstf, int scan) {
        System.out.println("\n--- Comparison ---");
        System.out.println("FCFS Total Distance: " + fcfs);
        System.out.println("SSTF Total Distance: " + sstf);
        System.out.println("SCAN Total Distance: " + scan);

        int best = Math.min(fcfs, Math.min(sstf, scan));
        if (best == fcfs) System.out.println("Best algorithm: FCFS");
        else if (best == sstf) System.out.println("Best algorithm: SSTF");
        else System.out.println("Best algorithm: SCAN");
    }
}
