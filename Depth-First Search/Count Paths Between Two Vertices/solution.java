import java.util.*;

class Solution {
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {

        int MOD = 1_000_000_007;
        int V = adj.size();

        int[] indegree = new int[V];
        long[] dp = new long[V];

        // Calculate indegree of every vertex
        for (int i = 0; i < V; i++) {
            for (int node : adj.get(i)) {
                indegree[node]++;
            }
        }

        // Initialize topological sort
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < V; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        // Number of ways to reach u from u is 1
        dp[u] = 1;

        // Process vertices in topological order
        while (!queue.isEmpty()) {

            int curr = queue.poll();

            for (int next : adj.get(curr)) {

                dp[next] = (dp[next] + dp[curr]) % MOD;

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return (int) dp[v];
    }
}