import java.util.ArrayList;
import java.util.List;

/**
 * Helper class to represent a Transaction.
 */
class Transaction {
    String id;
    double fee;
    String timestamp;

    public Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    // Default toString format for standard output
    @Override
    public String toString() {
        return id + ":" + fee + "@" + timestamp;
    }
}

public class Problem1FeeSorting {

    /**
     * Bubble Sort for small batches (Ascending by fee)
     */
    public static void bubbleSort(List<Transaction> list) {
        int n = list.size();
        int passes = 0, swaps = 0;
        
        for (int i = 0; i < n - 1; i++) {
            passes++;
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    Transaction temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) break; // Early termination optimization
        }
        
        // Custom print to match the specific BubbleSort format requested
        System.out.print("BubbleSort (fees): [");
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i).id + ":" + list.get(i).fee);
            if (i < list.size() - 1) System.out.print(", ");
        }
        System.out.println("] // " + passes + " passes, " + swaps + " swaps");
    }

    /**
     * Insertion Sort for medium batches (Sort by Fee ascending, then Timestamp for stability)
     */
    public static void insertionSort(List<Transaction> list) {
        int n = list.size();
        for (int i = 1; i < n; i++) {
            Transaction key = list.get(i);
            int j = i - 1;

            // Shift elements that are greater than the key's fee
            // If fees are equal, sort by timestamp
            while (j >= 0 && (list.get(j).fee > key.fee || 
                 (list.get(j).fee == key.fee && list.get(j).timestamp.compareTo(key.timestamp) > 0))) {
                list.set(j + 1, list.get(j));
                j = j - 1;
            }
            list.set(j + 1, key);
        }
        System.out.println("InsertionSort (fee+ts): " + list);
    }

    /**
     * Flags high-fee outliers (> $50)
     */
    public static void identifyOutliers(List<Transaction> list) {
        System.out.print("High-fee outliers (> $50): ");
        boolean found = false;
        for (Transaction t : list) {
            if (t.fee > 50.0) {
                System.out.print(t.id + " ");
                found = true;
            }
        }
        if (!found) System.out.print("none");
        System.out.println();
    }

    public static void main(String[] args) {
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));

        // 1. Test Bubble Sort
        // We pass a copy of the list so the original remains unsorted for the next test
        bubbleSort(new ArrayList<>(transactions));

        // 2. Test Insertion Sort
        insertionSort(new ArrayList<>(transactions));

        // 3. Outlier check
        identifyOutliers(transactions);
    }
}