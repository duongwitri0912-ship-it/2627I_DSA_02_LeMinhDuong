import java.util.*;

public class Floyd_Truyvet {
    static final int INF = 1_000_000_000;

    static class Result {
        int[][] dist;
        int[][] next;

        Result(int[][] dist, int[][] next) {
            this.dist = dist;
            this.next = next;
        }
    }

    public static Result floydWarshall(int n, int[][] edges) {
        int[][] dist = new int[n + 1][n + 1];
        int[][] next = new int[n + 1][n + 1];

        // Khởi tạo ma trận khoảng cách và ma trận truy vết
        for (int i = 1; i <= n; i++) {
            Arrays.fill(dist[i], INF);
            Arrays.fill(next[i], -1);
            dist[i][i] = 0;
            next[i][i] = i;
        }

        // Nạp các cạnh vào ma trận (đồ thị vô hướng)
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            dist[u][v] = w;
            next[u][v] = v;

            dist[v][u] = w;
            next[v][u] = u;
        }

        // Thuật toán Floyd-Warshall: thử đi qua đỉnh trung gian k
        for (int k = 1; k <= n; k++) {
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n; j++) {
                    if (dist[i][k] != INF && dist[k][j] != INF) {
                        if (dist[i][k] + dist[k][j] < dist[i][j]) {
                            dist[i][j] = dist[i][k] + dist[k][j];
                            next[i][j] = next[i][k];
                        }
                    }
                }
            }
        }

        return new Result(dist, next);
    }

    // Hàm truy vết đường đi từ u đến v
    public static List<Integer> getPath(int[][] next, int u, int v) {
        List<Integer> path = new ArrayList<>();
        if (next[u][v] == -1) {
            return path;
        }

        int current = u;
        path.add(current);
        while (current != v) {
            current = next[current][v];
            path.add(current);
        }
        return path;
    }

    public static void main(String[] args) {
        int n = 6;
        // Danh sách cạnh: {đỉnh_1, đỉnh_2, trọng_số}
        int[][] edges = {
                {1, 2, 4},
                {1, 3, 2},
                {2, 3, 1},
                {2, 4, 5},
                {3, 4, 8},
                {3, 5, 10},
                {4, 5, 2},
                {4, 6, 6},
                {5, 6, 3}
        };

        Result result = floydWarshall(n, edges);

        int startNode = 2;
        int targetNode = 6;
        List<Integer> shortestPath = getPath(result.next, startNode, targetNode);

        if (shortestPath.isEmpty()) {
            System.out.println("Không có đường đi từ " + startNode + " đến " + targetNode);
        } else {
            List<String> pathStrList = new ArrayList<>();
            for (int node : shortestPath) {
                pathStrList.add(String.valueOf(node));
            }
            String pathStr = String.join(" -> ", pathStrList);
            System.out.println("Đường đi ngắn nhất từ " + startNode + " đến " + targetNode + ": "
                    + pathStr + " (Tổng chi phí: " + result.dist[startNode][targetNode] + ")");
        }
    }
}
