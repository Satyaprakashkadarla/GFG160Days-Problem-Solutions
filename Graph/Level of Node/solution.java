import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        if (x == 0) {
            return 0;
        }

        int v = adj.size();
        boolean[] visited = new boolean[v];
        Queue<Integer> queue = new ArrayDeque<>();

        visited[0] = true;
        queue.offer(0);

        int level = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            level++;

            for (int i = 0; i < size; i++) {
                int curr = queue.poll();

                for (int neighbor : adj.get(curr)) {
                    if (neighbor == x) {
                        return level;
                    }
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }
        }

        return -1;
    }
}