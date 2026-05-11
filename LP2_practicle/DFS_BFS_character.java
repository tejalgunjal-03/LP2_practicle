import java.util.*;

class Graph {

    int vertices;

    ArrayList<ArrayList<Character>> adj;

    // Constructor
    Graph(int v) {

        vertices = v;

        adj = new ArrayList<>();

        for (int i = 0; i < v; i++) {

            adj.add(new ArrayList<>());
        }
    }

    // Add Edge
    void addEdge(char u, char v) {

        // Convert to uppercase
        u = Character.toUpperCase(u);
        v = Character.toUpperCase(v);

        int indexU = u - 'A';
        int indexV = v - 'A';

        adj.get(indexU).add(v);
        adj.get(indexV).add(u);
    }

    // DFS Traversal
    void DFS(char start, boolean visited[]) {

        start = Character.toUpperCase(start);

        int index = start - 'A';

        visited[index] = true;

        System.out.print(start + " ");

        for (char n : adj.get(index)) {

            int nextIndex = n - 'A';

            if (!visited[nextIndex]) {

                DFS(n, visited);
            }
        }
    }

    // BFS Traversal
    void BFS(char start) {

        start = Character.toUpperCase(start);

        boolean visited[] = new boolean[vertices];

        Queue<Character> q = new LinkedList<>();

        int index = start - 'A';

        visited[index] = true;

        q.add(start);

        while (!q.isEmpty()) {

            char node = q.poll();

            System.out.print(node + " ");

            int nodeIndex = node - 'A';

            for (char n : adj.get(nodeIndex)) {

                int nextIndex = n - 'A';

                if (!visited[nextIndex]) {

                    visited[nextIndex] = true;

                    q.add(n);
                }
            }
        }
    }

    // Display Graph
    void display() {

        for (int i = 0; i < vertices; i++) {

            System.out.print((char)(i + 'A') + " -> ");

            for (char n : adj.get(i)) {

                System.out.print(n + " ");
            }

            System.out.println();
        }
    }
}

public class DFS_BFS_character {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");

        int v = sc.nextInt();

        System.out.print("Enter number of edges: ");

        int e = sc.nextInt();

        Graph g = new Graph(v);

        System.out.println("Enter edges:");

        for (int i = 0; i < e; i++) {

            char u = sc.next().charAt(0);

            char w = sc.next().charAt(0);

            g.addEdge(u, w);
        }

        int choice;

        do {

            System.out.println("\n1. DFS");
            System.out.println("2. BFS");
            System.out.println("3. Display");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    boolean visited[] = new boolean[v];

                    System.out.print("Enter starting vertex: ");

                    char s1 = sc.next().charAt(0);

                    System.out.println("\nDFS Traversal:");

                    g.DFS(s1, visited);

                    System.out.println();

                    break;

                case 2:

                    System.out.print("Enter starting vertex: ");

                    char s2 = sc.next().charAt(0);

                    System.out.println("\nBFS Traversal:");

                    g.BFS(s2);

                    System.out.println();

                    break;

                case 3:

                    System.out.println("\nAdjacency List:");

                    g.display();

                    break;

                case 4:

                    System.out.println("Program Ended");

                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 4);

        sc.close();
    }
}