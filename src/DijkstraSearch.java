import java.util.*;

public class DijkstraSearch<V> extends Search<V> {

    public DijkstraSearch(WeightedGraph<V> graph, Vertex<V> source) {
        super(source);
        dijkstra(graph, source);
    }

    private void dijkstra(WeightedGraph<V> graph, Vertex<V> source) {
        Map<Vertex<V>, Double> dist = new HashMap<>();
        for (Vertex<V> v : graph.getVertices()) {
            dist.put(v, Double.MAX_VALUE);
        }
        dist.put(source, 0.0);

        PriorityQueue<Vertex<V>> pq = new PriorityQueue<>(
                Comparator.comparingDouble(v -> dist.getOrDefault(v, Double.MAX_VALUE))
        );
        pq.add(source);
        marked.add(source);

        while (!pq.isEmpty()) {
            Vertex<V> current = pq.poll();
            for (Map.Entry<Vertex<V>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double newDist = dist.get(current) + entry.getValue();
                if (newDist < dist.getOrDefault(neighbor, Double.MAX_VALUE)) {
                    dist.put(neighbor, newDist);
                    edgeTo.put(neighbor, current);
                    marked.add(neighbor);
                    pq.add(neighbor);
                }
            }
        }
    }
}