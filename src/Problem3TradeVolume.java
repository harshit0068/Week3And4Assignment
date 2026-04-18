import java.util.Arrays;

/**
 * Helper class for Trade data.
 */
class Trade {
    String id;
    int volume;

    public Trade(String id, int volume) {
        this.id = id;
        this.volume = volume;
    }

    @Override
    public String toString() {
        return id.replace("trade", "") + ":" + volume;
    }
}

public class Problem3TradeVolume {

    // MERGE SORT (Ascending) - Guaranteed O(n log n)
    public static void mergeSort(Trade[] trades) {
        if (trades.length < 2) return;
        int mid = trades.length / 2;
        Trade[] left = Arrays.copyOfRange(trades, 0, mid);
        Trade[] right = Arrays.copyOfRange(trades, mid, trades.length);
        
        mergeSort(left);
        mergeSort(right);
        merge(trades, left, right);
    }

    private static void merge(Trade[] target, Trade[] left, Trade[] right) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i].volume <= right[j].volume) target[k++] = left[i++];
            else target[k++] = right[j++];
        }
        while (i < left.length) target[k++] = left[i++];
        while (j < right.length) target[k++] = right[j++];
    }

    // QUICK SORT (Descending) - Average O(n log n)
    public static void quickSort(Trade[] trades, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(trades, low, high);
            quickSort(trades, low, pivotIndex - 1);
            quickSort(trades, pivotIndex + 1, high);
        }
    }

    private static int partition(Trade[] trades, int low, int high) {
        int pivot = trades[high].volume;
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (trades[j].volume >= pivot) { // Sort DESC
                i++;
                Trade temp = trades[i];
                trades[i] = trades[j];
                trades[j] = temp;
            }
        }
        Trade temp = trades[i + 1];
        trades[i + 1] = trades[high];
        trades[high] = temp;
        return i + 1;
    }

    public static void main(String[] args) {
        Trade[] trades = {
            new Trade("trade3", 500),
            new Trade("trade1", 100),
            new Trade("trade2", 300)
        };

        // 1. Merge Sort (Ascending)
        Trade[] mergeArr = trades.clone();
        mergeSort(mergeArr);
        System.out.println("MergeSort: " + Arrays.toString(mergeArr));

        // 2. Quick Sort (Descending)
        Trade[] quickArr = trades.clone();
        quickSort(quickArr, 0, quickArr.length - 1);
        System.out.println("QuickSort (desc): " + Arrays.toString(quickArr));

        // 3. Total Volume
        int total = 0;
        for (Trade t : trades) total += t.volume;
        System.out.println("Merged morning+afternoon total: " + total);
    }
}