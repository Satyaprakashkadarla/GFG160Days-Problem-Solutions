
import java.util.*;

class Solution {
    int reachableRooms(int n, int[][] gates) {
        List<Integer>[] adj = new ArrayList[n + 1];
        List<Integer>[] rev = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
            rev[i] = new ArrayList<>();
        }

        for (int[] edge : gates) {
            int u = edge[0];
            int v = edge[1];

            adj[u].add(v);
            rev[v].add(u);
        }

        boolean[] visited = new boolean[n + 1];
        Stack<Integer> stack = new Stack<>();

        // First DFS: finishing order
        for (int i = 1; i <= n; i++) {
            if (!visited[i]) {
                dfs1(i, adj, visited, stack);
            }
        }

        Arrays.fill(visited, false);

        int[] component = new int[n + 1];
        int compCount = 0;

        // Second DFS: identify SCCs
        while (!stack.isEmpty()) {
            int node = stack.pop();

            if (!visited[node]) {
                compCount++;
                dfs2(node, rev, visited, component, compCount);
            }
        }

        // Find SCCs having outgoing edges
        boolean[] hasOutgoing = new boolean[compCount + 1];

        for (int[] edge : gates) {
            int u = edge[0];
            int v = edge[1];

            if (component[u] != component[v]) {
                hasOutgoing[component[u]] = true;
            }
        }

        // Count vertices in the unique sink SCC
        int sinkCount = 0;
        int sinkComponent = -1;

        for (int i = 1; i <= compCount; i++) {
            if (!hasOutgoing[i]) {
                sinkCount++;
                sinkComponent = i;
            }
        }

        if (sinkCount != 1) return 0;

        int ans = 0;

        for (int i = 1; i <= n; i++) {
            if (component[i] == sinkComponent) {
                ans++;
            }
        }

        return ans;
    }

    void dfs1(int node, List<Integer>[] adj,
              boolean[] visited, Stack<Integer> stack) {

        visited[node] = true;

        for (int next : adj[node]) {
            if (!visited[next]) {
                dfs1(next, adj, visited, stack);
            }
        }

        stack.push(node);
    }

    void dfs2(int node, List<Integer>[] rev,
              boolean[] visited, int[] component,
              int id) {

        visited[node] = true;
        component[node] = id;

        for (int next : rev[node]) {
            if (!visited[next]) {
                dfs2(next, rev, visited, component, id);
            }
        }
    }
}
