import java.util.*;

public class Dijkstra_Start2 {

    static class Result {
        Map<Integer, Integer> distances;
        Map<Integer, Integer> previousNodes;

        Result(Map<Integer, Integer> distances, Map<Integer, Integer> previousNodes) {
            this.distances = distances;
            this.previousNodes = previousNodes;
        }
    }

    public static Result dijkstra(Map<Integer, Map<Integer, Integer>> graph, int start) {
        Map<Integer, Integer> distances = new HashMap<>();
        Map<Integer, Integer> previousNodes = new HashMap<>();

        for (int node : graph.keySet()) {
            distances.put(node, Integer.MAX_VALUE);
            previousNodes.put(node, null);
        }
        distances.put(start, 0);

        PriorityQueue<int[]> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        priorityQueue.offer(new int[]{0, start});

        while (!priorityQueue.isEmpty()) {
            int[] current = priorityQueue.poll();
            int currentDistance = current[0];
            int currentNode = current[1];

            if (currentDistance > distances.get(currentNode)) {
                continue;
            }

            Map<Integer, Integer> neighbors = graph.get(currentNode);
            if (neighbors != null) {
                for (Map.Entry<Integer, Integer> entry : neighbors.entrySet()) {
                    int neighbor = entry.getKey();
                    int weight = entry.getValue();
                    int distance = currentDistance + weight;

                    if (distance < distances.get(neighbor)) {
                        distances.put(neighbor, distance);
                        previousNodes.put(neighbor, currentNode);
                        priorityQueue.offer(new int[]{distance, neighbor});
                    }
                }
            }
        }

        return new Result(distances, previousNodes);
    }

    public static List<Integer> getPath(Map<Integer, Integer> previousNodes, int target) {
        List<Integer> path = new ArrayList<>();
        Integer current = target;
        while (current != null) {
            path.add(current);
            current = previousNodes.get(current);
        }
        Collections.reverse(path);
        return path;
    }

    public static void main(String[] args) {
        Map<Integer, Map<Integer, Integer>> graph = new HashMap<>();
        graph.put(1, Map.of(2, 4, 3, 2));
        graph.put(2, Map.of(1, 4, 3, 1, 4, 5));
        graph.put(3, Map.of(1, 2, 2, 1, 4, 8, 5, 10));
        graph.put(4, Map.of(2, 5, 3, 8, 5, 2, 6, 6));
        graph.put(5, Map.of(3, 10, 4, 2, 6, 3));
        graph.put(6, Map.of(4, 6, 5, 3));

        int startNode = 2;
        int targetNode = 6;

        Result result = dijkstra(graph, startNode);
        List<Integer> shortestPath = getPath(result.previousNodes, targetNode);

        List<String> pathStrList = new ArrayList<>();
        for (int node : shortestPath) {
            pathStrList.add(String.valueOf(node));
        }
        String pathStr = String.join(" -> ", pathStrList);

        System.out.println("Khoảng cách ngắn nhất từ " + startNode + " đến các đỉnh: " + result.distances);
        System.out.println("Đường đi ngắn nhất từ " + startNode + " đến " + targetNode + ": " + pathStr + " (Tổng chi phí: " + result.distances.get(targetNode) + ")");
    }
}