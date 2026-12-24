import java.util.*;

class Solution {
    public int longestEqualK(int[] arr, int k) {
        int left = 0;
        int ans = 0;
        long sum = 0;

        Deque<Integer> dq = new ArrayDeque<>();

        for (int right = 0; right < arr.length; right++) {

            sum += arr[right];

            // Maintain decreasing order in deque
            while (!dq.isEmpty() &&
                   arr[dq.peekLast()] <= arr[right]) {
                dq.pollLast();
            }

            dq.offerLast(right);

            // Calculate required increments
            while ((long) arr[dq.peekFirst()] * (right - left + 1) - sum > k) {

                if (dq.peekFirst() == left) {
                    dq.pollFirst();
                }

                sum -= arr[left];
                left++;
            }

            ans = Math.max(ans, right - left + 1);
        }

        return ans;
    }
}