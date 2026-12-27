class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        int d = r - l;

        // Longest possible sequence is l..r..l
        if (n > 2L * d + 1) {
            return new int[]{-1};
        }

        // Elements before the peak (as few as possible)
        int k = Math.max(1, n - 1 - d);

        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = r - Math.abs(i - k);
        }
        return res;
    }
}