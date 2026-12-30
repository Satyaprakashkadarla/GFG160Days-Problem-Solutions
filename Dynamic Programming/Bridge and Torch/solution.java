import java.util.*;

class Solution {
    public int minTime(int[] times) {
        Arrays.sort(times);

        int n = times.length;
        long total = 0;

        while (n > 3) {
            // Strategy 1:
            // Fastest two help the slowest two cross
            long option1 = times[1] + times[0] + times[n - 1] + times[1];

            // Strategy 2:
            // Fastest person escorts each slow person
            long option2 = times[n - 1] + times[0]
                         + times[n - 2] + times[0];

            total += Math.min(option1, option2);

            n -= 2;
        }

        // Handle remaining 1, 2, or 3 people
        if (n == 3) {
            total += times[0] + times[1] + times[2];
        } else if (n == 2) {
            total += times[1];
        } else if (n == 1) {
            total += times[0];
        }

        return (int) total;
    }
}