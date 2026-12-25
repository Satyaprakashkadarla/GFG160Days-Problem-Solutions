class Solution {
    public int findNthTerm(int n, int[] arr) {
        final long MOD = 1_000_000_007L;
        int k = arr.length;

        long[] dp = new long[n + 1];

        for (int i = 0; i < k; i++) {
            dp[i] = arr[i] % MOD;
        }

        long product = 1;

        for (int i = 0; i < k; i++) {
            product = (product * dp[i]) % MOD;
        }

        for (int i = k; i <= n; i++) {
            dp[i] = product;

            // Remove the oldest term and include the new term.
            product = (product * dp[i]) % MOD;

            // Modular inverse to remove dp[i-k].
            product = (product * modInverse(dp[i - k], MOD)) % MOD;
        }

        return (int) dp[n];
    }

    private long modInverse(long a, long mod) {
        return modPow(a, mod - 2, mod);
    }

    private long modPow(long a, long b, long mod) {
        long result = 1;

        while (b > 0) {
            if ((b & 1) == 1) {
                result = (result * a) % mod;
            }

            a = (a * a) % mod;
            b >>= 1;
        }

        return result;
    }
}