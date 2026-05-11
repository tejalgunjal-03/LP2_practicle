import java.util.*;

public class PrimsMST {

    int V;

    // Constructor
    PrimsMST(int v) {

        V = v;
    }

    // Find minimum key vertex
    int minKey(int key[], boolean mstSet[]) {

        int min = Integer.MAX_VALUE;

        int minIndex = -1;

        for (int v = 0; v < V; v++) {

            if (!mstSet[v] && key[v] < min) {

                min = key[v];

                minIndex = v;
            }
        }

        return minIndex;
    }

    // Print MST
    void printMST(int parent[], int graph[][]) {

        int totalCost = 0;

        System.out.println("\nEdge \tWeight");

        for (int i = 1; i < V; i++) {

            System.out.println(parent[i] +
                    " - " + i +
                    "\t" + graph[i][parent[i]]);

            totalCost += graph[i][parent[i]];
        }

        System.out.println("\nTotal Cost = " + totalCost);
    }

    // Prim's Algorithm
    void primMST(int graph[][]) {

        int parent[] = new int[V];

        int key[] = new int[V];

        boolean mstSet[] = new boolean[V];

        // Initialize arrays
        for (int i = 0; i < V; i++) {

            key[i] = Integer.MAX_VALUE;

            mstSet[i] = false;
        }

        // Start from vertex 0
        key[0] = 0;

        parent[0] = -1;

        // Build MST
        for (int count = 0; count < V - 1; count++) {

            int u = minKey(key, mstSet);

            mstSet[u] = true;

            for (int v = 0; v < V; v++) {

                if (graph[u][v] != 0 &&
                        !mstSet[v] &&
                        graph[u][v] < key[v]) {

                    parent[v] = u;

                    key[v] = graph[u][v];
                }
            }
        }

        printMST(parent, graph);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");

        int v = sc.nextInt();

        int graph[][] = new int[v][v];

        System.out.println("\nEnter Adjacency Matrix:");

        for (int i = 0; i < v; i++) {

            for (int j = 0; j < v; j++) {

                graph[i][j] = sc.nextInt();
            }
        }

        PrimsMST t = new PrimsMST(v);

        t.primMST(graph);

        sc.close();
    }
}