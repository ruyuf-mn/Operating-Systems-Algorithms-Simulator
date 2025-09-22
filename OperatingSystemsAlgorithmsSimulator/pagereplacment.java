package OperatingSystemsAlgorithmsSimulator;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class pagereplacment {

    static int nextIndex = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of frames: ");
        int frames = sc.nextInt();

        int[] pages = new int[20];
        System.out.println("Enter 20 page references: ");
        for (int i = 0; i < 20; i++) {
            pages[i] = sc.nextInt();
        }

        System.out.println("\nFIFO:");
        int fifoFaults = fifo(pages, frames);

        System.out.println("\nLRU:");
        int lruFaults = lru(pages, frames);

        System.out.println("\nOptimal:");
        int optimalFaults = optimal(pages, frames);

        System.out.println("\nAnalysis of Algorithms:");

        if (fifoFaults < lruFaults && fifoFaults < optimalFaults) {
            System.out.println("FIFO worked best. It had the fewest page faults.");
        } else if (lruFaults < fifoFaults && lruFaults < optimalFaults) {
            System.out.println("LRU worked best It had the fewest page faults.");
        } else if (optimalFaults < fifoFaults && optimalFaults < lruFaults) {
            System.out.println("Optimal worked best It had the fewest page faults");
        } else if (fifoFaults == lruFaults && fifoFaults < optimalFaults) {
            System.out.println("FIFO and LRU performed the same and were better than Optimal");
        } else if (fifoFaults == optimalFaults && fifoFaults < lruFaults) {
            System.out.println("FIFO and Optimal performed the same and were better than LRU");
        } else if (lruFaults == optimalFaults && lruFaults < fifoFaults) {
            System.out.println("LRU and Optimal performed the same and were better than FIFO");
        } else {
            System.out.println("All algorithms had the same number of page faults.");
        }

    }

    public static int fifo(int[] pages, int frames) {
        List<Integer> memory = new ArrayList<>();
        int pageFaults = 0;

        for (int i = 0; i < pages.length; i++) {
            if (!memory.contains(pages[i])) {
                if (memory.size() < frames) {
                    memory.add(pages[i]);
                } else {
                    memory.set(nextIndex, pages[i]);
                    nextIndex = (nextIndex + 1) % frames;
                }
                pageFaults++;
                System.out.println("Page fault: " + memory);
            } else {
                System.out.println("No page fault: " + memory);
            }
        }
        return pageFaults;
    }

    public static int lru(int[] pages, int frames) {
        List<Integer> memory = new ArrayList<>();
        int pageFaults = 0;

        for (int i = 0; i < pages.length; i++) {
            if (!memory.contains(pages[i])) {
                if (memory.size() < frames) {
                    memory.add(pages[i]);
                } else {
                    memory.remove(0);
                    memory.add(pages[i]);
                }
                pageFaults++;
                System.out.println("Page fault: " + memory);
            } else {
                memory.remove((Integer) pages[i]);
                memory.add(pages[i]);
                System.out.println("No page fault: " + memory);
            }
        }
        return pageFaults;
    }

    public static int optimal(int[] pages, int frames) {
        List<Integer> memory = new ArrayList<>();
        int pageFaults = 0;

        for (int i = 0; i < pages.length; i++) {
            if (!memory.contains(pages[i])) {
                if (memory.size() < frames) {
                    memory.add(pages[i]);
                } else {
                    int replaceIndex = findReplaceIndex(pages, memory, i);
                    memory.set(replaceIndex, pages[i]);
                }
                pageFaults++;
                System.out.println("Page fault: " + memory);
            } else {
                System.out.println("No page fault: " + memory);
            }
        }
        return pageFaults;
    }

    public static int findReplaceIndex(int[] pages, List<Integer> memory, int currentIndex) {
        int farthest = -1;
        int replaceIndex = 0;

        for (int i = 0; i < memory.size(); i++) {
            int page = memory.get(i);
            int nextUse = findNextUse(pages, currentIndex + 1, page);
            if (nextUse > farthest) {
                farthest = nextUse;
                replaceIndex = i;
            }
        }
        return replaceIndex;
    }

    public static int findNextUse(int[] pages, int start, int page) {
        for (int i = start; i < pages.length; i++) {
            if (pages[i] == page) {
                return i;
            }
        }
        return pages.length;
    }
}
