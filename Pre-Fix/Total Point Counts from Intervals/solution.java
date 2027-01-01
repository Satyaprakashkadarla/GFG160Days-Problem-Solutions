class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] diff = new int[n + 1];

        // Apply range updates
        for (int[] in : intervals) {
            int l = in[0];
            int r = in[1];
            int count = in[2];

            diff[l] += count;
            diff[r + 1] -= count;
        }

        // Calculate prefix sum
        int[] ans = new int[n];
        ans[0] = diff[0];

        for (int i = 1; i < n; i++) {
            ans[i] = ans[i - 1] + diff[i];
        }

        return ans;
    }
}