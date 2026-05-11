import java.util.*;

class Graph {

    int vertices;

    ArrayList<ArrayList<Integer>> adj;

    // Constructor
    Graph(int v) {

        vertices = v;

        adj = new ArrayList<>();

        for (int i = 0; i < v; i++) {

            adj.add(new ArrayList<>());
        }
    }

    // Add Edge
    void addEdge(int u, int v) {

        adj.get(u).add(v);

        adj.get(v).add(u);
    }

    // DFS Traversal
    void DFS(int start, boolean visited[]) {

        visited[start] = true;

        System.out.print(start + " ");

        for (int n : adj.get(start)) {

            if (!visited[n]) {

                DFS(n, visited);
            }
        }
    }

    // BFS Traversal
    void BFS(int start) {

        boolean visited[] = new boolean[vertices];

        Queue<Integer> q = new LinkedList<>();

        visited[start] = true;

        q.add(start);

        while (!q.isEmpty()) {

            int node = q.poll();

            System.out.print(node + " ");

            for (int n : adj.get(node)) {

                if (!visited[n]) {

                    visited[n] = true;

                    q.add(n);
                }
            }
        }
    }

    // Display Graph
    void display() {

        for (int i = 0; i < vertices; i++) {

            System.out.print(i + " -> ");

            for (int n : adj.get(i)) {

                System.out.print(n + " ");
            }

            System.out.println();
        }
    }
}

public class DFS_BFS_Integer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");

        int v = sc.nextInt();

        System.out.print("Enter number of edges: ");

        int e = sc.nextInt();

        Graph g = new Graph(v);

        System.out.println("Enter edges:");

        for (int i = 0; i < e; i++) {

            int u = sc.nextInt();

            int w = sc.nextInt();

            // Check valid vertices
            if (u >= v || w >= v || u < 0 || w < 0) {

                System.out.println("Invalid Edge");

                i--;

                continue;
            }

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

                    int s1 = sc.nextInt();

                    if (s1 >= v || s1 < 0) {

                        System.out.println("Invalid Vertex");

                        break;
                    }

                    System.out.println("\nDFS Traversal:");

                    g.DFS(s1, visited);

                    System.out.println();

                    break;

                case 2:

                    System.out.print("Enter starting vertex: ");

                    int s2 = sc.nextInt();

                    if (s2 >= v || s2 < 0) {

                        System.out.println("Invalid Vertex");

                        break;
                    }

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