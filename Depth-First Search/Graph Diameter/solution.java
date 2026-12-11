import java.util.*;

class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        if (n <= 1) {
            return 0;
        }

        // First BFS from node 0 to find one endpoint of the diameter
        int[] first = bfs(0, n, adj);
        int farNode = first[0];

        // Second BFS from farNode to find the diameter length (in edges)
        int[] second = bfs(farNode, n, adj);
        return second[1];
    }

    // Returns {farthestNode, distanceFromStart}
    private int[] bfs(int start, int n, ArrayList<ArrayList<Integer>> adj) {
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        Queue<Integer> queue = new LinkedList<>();

        dist[start] = 0;
        queue.offer(start);

        int farthestNode = start;
        int maxDist = 0;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            if (dist[curr] > maxDist) {
                maxDist = dist[curr];
                farthestNode = curr;
            }

            for (int next : adj.get(curr)) {
                if (dist[next] == -1) {
                    dist[next] = dist[curr] + 1;
                    queue.offer(next);
                }
            }
        }

        return new int[]{farthestNode, maxDist};
    }
}