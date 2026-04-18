public class Problem6RiskThreshold {

    /**
     * Finds the Floor (largest value <= target) and Ceiling (smallest value >= target)
     */
    public static void findBands(int[] risks, int threshold) {
        int low = 0, high = risks.length - 1;
        int floor = -1, ceiling = -1;
        int comparisons = 0;

        while (low <= high) {
            comparisons++;
            int mid = low + (high - low) / 2;

            if (risks[mid] == threshold) {
                floor = risks[mid];
                ceiling = risks[mid];
                break;
            } else if (risks[mid] < threshold) {
                floor = risks[mid];
                low = mid + 1;
            } else {
                ceiling = risks[mid];
                high = mid - 1;
            }
        }

        System.out.println("Binary floor(" + threshold + "): " + (floor == -1 ? "None" : floor) + 
                           ", ceiling: " + (ceiling == -1 ? "None" : ceiling) + 
                           " (" + comparisons + " comps)");
    }

    public static void main(String[] args) {
        int[] sortedRisks = {10, 25, 50, 100};
        int threshold = 30;

        // Linear Search simulation (per problem statement)
        int linearComps = 0;
        boolean found = false;
        for (int r : sortedRisks) {
            linearComps++;
            if (r == threshold) { found = true; break; }
        }
        System.out.println("Linear: threshold=" + threshold + " -> " + (found ? "found" : "not found") + " (" + linearComps + " comps)");

        // Binary Search for floor/ceiling
        findBands(sortedRisks, threshold);
    }
}