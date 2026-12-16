
class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        boolean[] visited = new boolean[n];
        int odd = 0;

        // Count vertices with odd degree
        for (int i = 0; i < n; i++) {
            if (adj.get(i).size() % 2 != 0) {
                odd++;
            }
        }

        // More than 2 odd degree vertices
        if (odd != 0 && odd != 2) {
            return 0;
        }

        // Find first vertex with non-zero degree
        int start = -1;

        for (int i = 0; i < n; i++) {
            if (!adj.get(i).isEmpty()) {
                start = i;
                break;
            }
        }

        // Graph has no edges
        if (start == -1) {
            return 2;
        }

        // BFS to check connectivity
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int u = queue.poll();

            for (int v : adj.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    queue.offer(v);
                }
            }
        }

        // All non-isolated vertices must be connected
        for (int i = 0; i < n; i++) {
            if (!adj.get(i).isEmpty() && !visited[i]) {
                return 0;
            }
        }

        return odd == 0 ? 2 : 1;
    }
}
