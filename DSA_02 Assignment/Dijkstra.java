import java.util.*;

public class Dijkstra {

    static class Road {
        int dest, weight;

        Road(int dest, int weight) {
            this.dest = dest;
            this.weight = weight;
        }
    }

    static void shortestPath(List<List<Road>> graph, int src) {
        int V = graph.size();

        int[] dist = new int[V];
        int[] parent = new int[V];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        dist[src] = 0;

        PriorityQueue<int[]> pq =
                new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        pq.offer(new int[]{src, 0});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int u = current[0];
            int d = current[1];

            if (d > dist[u]) continue;

            for (Road r : graph.get(u)) {
                int v = r.dest;
                int weight = r.weight;

                if (dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    parent[v] = u;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }

        int dest = V - 1;

        System.out.println("Minimum Toll Cost = " + dist[dest]);

        List<Integer> path = new ArrayList<>();
        for (int v = dest; v != -1; v = parent[v]) {
            path.add(v);
        }

        Collections.reverse(path);

        System.out.println("Path = " + path);
    }

    public static void main(String[] args) {

        int V = 5; // KIR=0, KHA=1, KRD=2, DEH=3, PUN=4

        List<List<Road>> graph = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }

        graph.get(0).add(new Road(1, 10));
        graph.get(1).add(new Road(2, 15));
        graph.get(2).add(new Road(3, 20));
        graph.get(3).add(new Road(4, 10));

        shortestPath(graph, 0);
    }
}