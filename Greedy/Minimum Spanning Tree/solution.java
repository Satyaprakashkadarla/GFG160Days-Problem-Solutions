
class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();

        boolean[] visited = new boolean[n];

        // {weight, node}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        pq.offer(new int[]{0, 0});

        int mstWeight = 0;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();

            int weight = curr[0];
            int node = curr[1];

            // Skip already visited nodes
            if (visited[node]) {
                continue;
            }

            visited[node] = true;
            mstWeight += weight;

            // Explore adjacent nodes
            for (ArrayList<Integer> edge : adj.get(node)) {
                int nextNode = edge.get(0);
                int edgeWeight = edge.get(1);

                if (!visited[nextNode]) {
                    pq.offer(new int[]{edgeWeight, nextNode});
                }
            }
        }

        return mstWeight;
    }
}
