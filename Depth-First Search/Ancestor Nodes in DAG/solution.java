
import java.util.*;

class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        int[] indegree = new int[V];

        // Calculate indegree
        for (int u = 0; u < V; u++) {
            for (int v : adj.get(u)) {
                indegree[v]++;
            }
        }

        // Store ancestors using TreeSet (automatically sorted)
        TreeSet<Integer>[] ancestors = new TreeSet[V];

        for (int i = 0; i < V; i++) {
            ancestors[i] = new TreeSet<>();
        }

        // Topological sorting
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < V; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int u = queue.poll();

            for (int v : adj.get(u)) {

                // u is an ancestor of v
                ancestors[v].add(u);

                // All ancestors of u are also ancestors of v
                ancestors[v].addAll(ancestors[u]);

                indegree[v]--;

                if (indegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        // Convert TreeSets to ArrayLists
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            result.add(new ArrayList<>(ancestors[i]));
        }

        return result;
    }
}
