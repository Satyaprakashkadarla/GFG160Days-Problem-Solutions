import java.util.Arrays;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        if (n == 0) return 0;

        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }

        Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));

        int deques = 1;
        boolean increasing = false;

        for (int i = 1; i < n; i++) {
            if (pairs[i][1] > pairs[i - 1][1]) {
                increasing = true;
            } else if (increasing) {
                deques++;
                increasing = false;
            }
        }

        return deques;
    }
}
