
class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        int[] color = new int[n];
        Arrays.fill(color, -1);

        // Handle disconnected components
        for (int i = 0; i < n; i++) {

            if (color[i] != -1) continue;

            Queue<Integer> q = new LinkedList<>();
            q.offer(i);
            color[i] = 0;

            while (!q.isEmpty()) {
                int node = q.poll();

                for (int neighbor : adj.get(node)) {

                    // Same color on adjacent vertices
                    if (color[neighbor] == color[node]) {
                        return false;
                    }

                    // Assign opposite color
                    if (color[neighbor] == -1) {
                        color[neighbor] = 1 - color[node];
                        q.offer(neighbor);
                    }
                }
            }
        }

        return true;
    }
}
