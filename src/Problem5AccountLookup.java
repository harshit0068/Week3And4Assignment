
/**
 * Problem 5: Account ID Lookup in Transaction Logs
 */
public class Problem5AccountLookup {

    /**
     * Linear Search: Finds first occurrence of accountId.
     * Complexity: O(n)
     */
    public static int linearSearch(String[] logs, String target) {
        int comparisons = 0;
        for (int i = 0; i < logs.length; i++) { 
            comparisons++;
            if (logs[i].equals(target)) {
                System.out.println("Linear first " + target + ": index " + i + " (" + comparisons + " comparisons)");
                return i;
            }
        }
        System.out.println("Linear " + target + ": not found (" + comparisons + " comparisons)");
        return -1;
    }

    /**
     * Binary Search: Finds exact match + count occurrences.
     * Complexity: O(log n)
     */
    public static void binarySearch(String[] logs, String target) {
        int low = 0;
        int high = logs.length - 1;
        int comparisons = 0;
        int foundIndex = -1;

        while (low <= high) {
            comparisons++;
            int mid = low + (high - low) / 2;
            int res = target.compareTo(logs[mid]);

            if (res == 0) {
                foundIndex = mid;
                break;
            } else if (res > 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        // Count occurrences
        int count = 0;
        if (foundIndex != -1) {
            for (String log : logs) {
                if (log.equals(target)) count++;
            }
        }

        System.out.println("Binary " + target + ": index " + foundIndex + " (" + comparisons + " comparisons), count = " + count);
    }

    public static void main(String[] args) {
        // Data must be sorted for Binary Search [cite: 875]
        String[] logs = {"accA", "accB", "accB", "accC"};
        
        linearSearch(logs, "accB");
        binarySearch(logs, "accB");
    }
}