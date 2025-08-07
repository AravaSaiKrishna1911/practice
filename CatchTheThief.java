import java.util.*;

public class CatchTheThief {
    static boolean isPartOfCycle(List<Integer>[] graph, int n, int node, int k) {
        boolean[] visited = new boolean[n];
        return dfsCycle(graph, node, -1, 0, visited, node, k);
    }

    static boolean dfsCycle(List<Integer>[] graph, int u, int parent, int depth, boolean[] visited, int start, int k) {
        visited[u] = true;
        for (int v : graph[u]) {
            if (!visited[v]) {
                if (dfsCycle(graph, v, u, depth + 1, visited, start, k))
                    return true;
            } else if (v != parent && depth + 1 >= k && v == start) {
                return true;
            }
        }
        return false;
    }

    static int[] bfsDist(List<Integer>[] graph, int start, int n) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        dist[start] = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : graph[u]) {
                if (dist[v] == Integer.MAX_VALUE) {
                    dist[v] = dist[u] + 1;
                    q.add(v);
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int T = sc.nextInt();
        int P = sc.nextInt();
        int M = sc.nextInt();
        List<Integer>[] graph = new ArrayList[N];
        for (int i = 0; i < N; i++) graph[i] = new ArrayList<>();
        for (int i = 0; i < M; i++) {
            int X = sc.nextInt();
            int Y = sc.nextInt();
            graph[X].add(Y);
            graph[Y].add(X);
        }

        // 1. If thief is part of a cycle of length >= 4, police can't catch
        if (isPartOfCycle(graph, N, T, 4)) {
            System.out.println("NO");
            return;
        }

        // 2. If police can't reach thief
        int[] thiefDist = bfsDist(graph, T, N);
        int[] policeDist = bfsDist(graph, P, N);
        if (policeDist[T] == Integer.MAX_VALUE) {
            System.out.println("NO");
            return;
        }

        // 3. If there is a cycle of length >= 4 and thief can reach it before police
        for (int node = 0; node < N; node++) {
            if (isPartOfCycle(graph, N, node, 4)) {
                if (thiefDist[node] < policeDist[node]) {
                    System.out.println("NO");
                    return;
                }
            }
        }

        System.out.println("YES");
    }
} 