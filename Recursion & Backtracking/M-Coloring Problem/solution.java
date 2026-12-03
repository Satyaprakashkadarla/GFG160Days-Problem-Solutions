
class Solution {

    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int V = adj.size();

        int[] color = new int[V];

        return solve(0, V, m, adj, color);
    }

    private boolean solve(int node, int V, int m,
                          ArrayList<ArrayList<Integer>> adj,
                          int[] color) {

        // All vertices successfully colored
        if (node == V) {
            return true;
        }

        // Try all available colors
        for (int c = 1; c <= m; c++) {

            if (isSafe(node, c, adj, color)) {

                color[node] = c;

                if (solve(node + 1, V, m, adj, color)) {
                    return true;
                }

                // Backtrack
                color[node] = 0;
            }
        }

        return false;
    }

    private boolean isSafe(int node, int c,
                           ArrayList<ArrayList<Integer>> adj,
                           int[] color) {

        for (int neighbor : adj.get(node)) {
            if (color[neighbor] == c) {
                return false;
            }
        }

        return true;
    }
}
