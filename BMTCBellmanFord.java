class Edge {
    int u, v, weight;

    Edge(int u, int v, int weight) {
        this.u = u;
        this.v = v;
        this.weight = weight;
    }
}

public class BMTCBellmanFord {

    static final int INF = 99999;

    static int[] bellmanFord(int vertices, Edge[] edges, int edgeCount, int source) {

        int[] dist = new int[vertices];

        // Initialize distances
        for (int i = 0; i < vertices; i++) {
            dist[i] = INF;
        }

        dist[source] = 0;

        // V-1 iterations
        for (int i = 1; i <= vertices - 1; i++) {

            boolean updated = false;

            for (int j = 0; j < edgeCount; j++) {

                Edge e = edges[j];

                if (dist[e.u] != INF &&
                    dist[e.u] + e.weight < dist[e.v]) {

                    dist[e.v] = dist[e.u] + e.weight;
                    updated = true;
                }
            }

            // Stop if no update
            if (!updated) {
                break;
            }
        }

        // Negative Cycle Detection
        for (int j = 0; j < edgeCount; j++) {

            Edge e = edges[j];

            if (dist[e.u] != INF &&
                dist[e.u] + e.weight < dist[e.v]) {

                System.out.println("Negative Cycle Detected!");
                return null;
            }
        }

        return dist;
    }

    public static void main(String[] args) {

        String[] hubs = {
            "MJC", "KEM", "JAY",
            "KOR", "WHF", "HBR", "MRT"
        };

        int V = 7;
        int E = 11;

        Edge[] edges = new Edge[E];

        int k = 0;

        edges[k++] = new Edge(0, 1, 8);    // MJC -> KEM
        edges[k++] = new Edge(0, 2, 5);    // MJC -> JAY
        edges[k++] = new Edge(0, 3, 12);   // MJC -> KOR
        edges[k++] = new Edge(2, 3, 4);    // JAY -> KOR
        edges[k++] = new Edge(1, 5, 7);    // KEM -> HBR
        edges[k++] = new Edge(1, 4, 10);   // KEM -> WHF
        edges[k++] = new Edge(3, 4, 6);    // KOR -> WHF
        edges[k++] = new Edge(3, 6, 9);    // KOR -> MRT
        edges[k++] = new Edge(4, 5, 3);    // WHF -> HBR
        edges[k++] = new Edge(4, 6, -3);   // WHF -> MRT
        edges[k++] = new Edge(5, 6, 11);   // HBR -> MRT

        int source = 0; // MJC

        int[] dist = bellmanFord(V, edges, E, source);

        if (dist != null) {

            System.out.println("Shortest Travel Times from MJC");
            System.out.println("--------------------------------");

            for (int i = 0; i < V; i++) {
                System.out.println(hubs[i] + " : " + dist[i] + " min");
            }
        }
    }
}