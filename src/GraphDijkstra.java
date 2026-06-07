import java.util.*;

public class GraphDijkstra {
    static class Edge {
        int src, dest, weight;
        public Edge(int src, int dest, int weight) {
            this.src = src;
            this.dest = dest;
            this.weight = weight;
        }
    }

    static class Pair implements Comparable<Pair> {
        int node, dist;
        public Pair(int node, int dist) {
            this.node = node;
            this.dist = dist;
        }

        @Override
        public int compareTo(Pair other) {
            return this.dist - other.dist; 
        }
    }

     static void createGraph(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        
        graph[1].add(new Edge(1, 2, 9));
        graph[1].add(new Edge(1, 3, 4));
        graph[2].add(new Edge(2, 4, 12));
        graph[2].add(new Edge(2, 5, 5));
        graph[3].add(new Edge(3, 2, 4));
        graph[3].add(new Edge(3, 5, 13));
        graph[4].add(new Edge(4, 6, 2));
        graph[5].add(new Edge(5, 4, 3));
        graph[5].add(new Edge(5, 6, 15));
    }

    static void dijkstra(ArrayList<Edge>[] graph, int src, int V) {
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        int[] dist = new int[V + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        pq.add(new Pair(src, 0));

        while (!pq.isEmpty()) {
            Pair curr = pq.poll();
            int node = curr.node;

            for (Edge e : graph[node]) {
                int u = e.src, v = e.dest, wt = e.weight;
                
                if (dist[u] + wt < dist[v]) { 
                    dist[v] = dist[u] + wt;
                    pq.add(new Pair(v, dist[v]));
                }
            }
        }

        
        System.out.println("Shortest distances from node " + src + ":");
        for (int i = 1; i <= V; i++) {
            System.out.println("To " + i + " -> " + (dist[i] == Integer.MAX_VALUE ? "INF" : dist[i]));
        }
    }

    public static void main(String[] args) {
        int V = 6; 
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[V + 1]; 
        createGraph(graph);
        
        System.out.println("Dijkstra's Algorithm:");
        dijkstra(graph, 1, V);
    }
}
