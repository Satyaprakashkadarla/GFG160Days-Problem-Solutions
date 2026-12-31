import java.util.*;

class Solution {
    public ArrayList<Integer> rotation(int n) {
        ArrayList<Integer> ans = new ArrayList<>(
            Collections.nCopies(n, 0)
        );

        int[] bit = new int[n + 1];

        // Initialize Fenwick Tree with all positions available
        for (int i = 1; i <= n; i++) {
            bit[i] = i & -i;
        }

        int pos = 0;

        for (int k = 1; k <= n; k++) {
            // Find the (pos + k)th available position
            pos = (pos + k) % (n - k + 1);

            int idx = 0;
            int sum = 0;

            // Fenwick Tree binary lifting
            for (int j = Integer.highestOneBit(n); j > 0; j >>= 1) {
                int next = idx + j;

                if (next <= n && sum + bit[next] < pos + 1) {
                    idx = next;
                    sum += bit[next];
                }
            }

            int target = idx + 1;
            ans.set(target - 1, k);

            // Remove this position from Fenwick Tree
            for (int j = target; j <= n; j += j & -j) {
                bit[j]--;
            }
        }

        return ans;
    }
}