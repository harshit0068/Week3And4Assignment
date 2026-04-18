import java.util.Arrays;

/**
 * Helper class to represent a Client with risk metrics.
 */
class Client {
    String id;
    int riskScore;
    double accountBalance;

    public Client(String id, int riskScore, double accountBalance) {
        this.id = id;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        // Formats output to match the sample: A:20
        return id.replace("client", "") + ":" + riskScore;
    }
}

public class Problem2RiskRanking {

    /**
     * Bubble Sort: Ascending by riskScore.
     * Includes a swap counter for the demo requirements.
     */
    public static void bubbleSort(Client[] clients) {
        int n = clients.length;
        int swaps = 0;
        
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (clients[j].riskScore > clients[j + 1].riskScore) {
                    Client temp = clients[j];
                    clients[j] = clients[j + 1];
                    clients[j + 1] = temp;
                    swaps++;
                }
            }
        }
        System.out.println("Bubble (asc): " + Arrays.toString(clients) + " // Swaps: " + swaps);
    }

    /**
     * Insertion Sort: Descending by riskScore + accountBalance.
     * This handles cases where risk scores are tied.
     */
    public static void insertionSort(Client[] clients) {
        int n = clients.length;
        
        for (int i = 1; i < n; i++) {
            Client key = clients[i];
            int j = i - 1;

            // Sort DESC: shift elements that have a LOWER risk score than the key
            while (j >= 0 && (clients[j].riskScore < key.riskScore || 
                 (clients[j].riskScore == key.riskScore && clients[j].accountBalance < key.accountBalance))) {
                
                clients[j + 1] = clients[j];
                j = j - 1;
            }
            clients[j + 1] = key;
        }
        System.out.println("Insertion (desc): " + Arrays.toString(clients));
    }

    /**
     * Identifies the top N highest risk clients post-sort.
     */
    public static void identifyTopRisks(Client[] clients, int topN) {
        System.out.print("Top " + topN + " risks: ");
        int limit = Math.min(clients.length, topN);
        
        for (int i = 0; i < limit; i++) {
            System.out.print(clients[i].id.replace("client", "") + "(" + clients[i].riskScore + ")");
            if (i < limit - 1) System.out.print(", ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Input: [clientC:80, clientA:20, clientB:50]
        Client[] clients = {
            new Client("clientC", 80, 1000.0),
            new Client("clientA", 20, 5000.0),
            new Client("clientB", 50, 2000.0)
        };

        // 1. Bubble Sort (Ascending)
        Client[] bubbleArr = clients.clone();
        bubbleSort(bubbleArr);

        // 2. Insertion Sort (Descending)
        Client[] insertionArr = clients.clone();
        insertionSort(insertionArr);

        // 3. Output Top 3 Risks
        identifyTopRisks(insertionArr, 3);
    }
}