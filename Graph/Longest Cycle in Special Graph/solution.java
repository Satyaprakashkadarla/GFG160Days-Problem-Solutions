class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] visited = new int[n];
        int[] dist = new int[n];

        int maxCycle = -1;
        int timer = 1;

        for (int i = 0; i < n; i++) {
            if (visited[i] != 0) continue;

            int node = i;
            int step = 0;

            while (node != -1 && visited[node] == 0) {
                visited[node] = timer;
                dist[node] = step++;

                node = adj.get(node).isEmpty()
                        ? -1 : adj.get(node).get(0);
            }

            // Cycle found in the current traversal
            if (node != -1 && visited[node] == timer) {
                maxCycle = Math.max(maxCycle,
                                    step - dist[node]);
            }

            timer++;
        }

        return maxCycle;
    }
}