import java.util.*;

public class AadhaarDFS {

    private int vertices;
    private LinkedList<Integer>[] adj;

    AadhaarDFS(int v) {
        vertices = v;
        adj = new LinkedList[v];

        for (int i = 0; i < v; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    void addEdge(int v, int w) {
        adj[v].add(w);
        adj[w].add(v);
    }

    int DFS(int v, boolean visited[]) {
        visited[v] = true;
        int size = 1;

        System.out.print(v + " ");

        for (int n : adj[v]) {
            if (!visited[n]) {
                size += DFS(n, visited);
            }
        }
        return size;
    }

    void findDisconnectedComponents() {
        boolean visited[] = new boolean[vertices];

        int componentCount = 0;

        System.out.println("Disconnected Components:");

        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                componentCount++;

                System.out.print("Component " + componentCount + ": ");

                int size = DFS(i, visited);

                System.out.println("\nSize = " + size);
                System.out.println();
            }
        }

        System.out.println("Total Components = " + componentCount);
    }

    public static void main(String[] args) {

        AadhaarDFS graph = new AadhaarDFS(8);

        // Component 1
        graph.addEdge(0, 1);
        graph.addEdge(1, 2);

        // Component 2
        graph.addEdge(3, 4);

        // Component 3
        graph.addEdge(5, 6);
        graph.addEdge(6, 7);

        graph.findDisconnectedComponents();

        System.out.println("\nTime Complexity = O(V + E)");
    }
}