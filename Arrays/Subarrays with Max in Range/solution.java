class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        return count(arr, r) - count(arr, l - 1);
    }

    private int count(int[] arr, int limit) {
        int count = 0;
        int current = 0;

        for (int num : arr) {
            if (num <= limit) {
                current++;
            } else {
                current = 0;
            }

            count += current;
        }

        return count;
    }
}