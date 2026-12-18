import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    private static final long INF = Long.MAX_VALUE / 4;

    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                           int src, int dest) {
        int maxNode = Math.max(src, dest);
        for (ArrayList<ArrayList<Integer>> list : adj) {
            for (ArrayList<Integer> edge : list) {
                if (!edge.isEmpty()) {
                    maxNode = Math.max(maxNode, edge.get(0));
                }
            }
        }

        int vCount = Math.max(maxNode, adj.size() - 1);
        boolean oneIndexedList = adj.size() > maxNode && (adj.isEmpty() || adj.get(0).isEmpty());

        long[] dist = new long[vCount + 1];
        Arrays.fill(dist, INF);

        // Reverse Dijkstra from dest: dist[u] = shortest distance from u to dest
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        dist[dest] = 0;
        pq.offer(new long[]{0L, dest});

        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            long d = top[0];
            int u = (int) top[1];

            if (d > dist[u]) {
                continue;
            }

            for (ArrayList<Integer> edge : getNeighbors(adj, u, oneIndexedList)) {
                int v = edge.get(0);
                long w = edge.get(1);

                if (v >= 1 && v <= vCount && d + w < dist[v]) {
                    dist[v] = d + w;
                    pq.offer(new long[]{dist[v], v});
                }
            }
        }

        ArrayList<Integer> result = new ArrayList<>();
        if (dist[src] >= INF) {
            result.add(-1);
            return result;
        }

        int curr = src;
        result.add(curr);

        while (curr != dest) {
            long rem = dist[curr];
            int bestNext = -1;

            for (ArrayList<Integer> edge : getNeighbors(adj, curr, oneIndexedList)) {
                int next = edge.get(0);
                long w = edge.get(1);

                if (next >= 1 && next <= vCount && dist[next] < INF && w + dist[next] == rem) {
                    if (bestNext == -1 || next < bestNext) {
                        bestNext = next;
                    }
                }
            }

            if (bestNext == -1) {
                ArrayList<Integer> unreachable = new ArrayList<>();
                unreachable.add(-1);
                return unreachable;
            }

            curr = bestNext;
            result.add(curr);
        }

        return result;
    }

    private ArrayList<ArrayList<Integer>> getNeighbors(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                                       int u, boolean oneIndexedList) {
        int idx = oneIndexedList ? u : u - 1;
        if (idx < 0 || idx >= adj.size()) {
            return new ArrayList<>();
        }
        return adj.get(idx);
    }
}