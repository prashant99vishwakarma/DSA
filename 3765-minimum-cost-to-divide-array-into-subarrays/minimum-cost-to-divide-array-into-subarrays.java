class Solution {
    long[] M, B;
    int head, tail;

    private boolean bad(int i1, int i2, long m3, long b3) {
        java.math.BigInteger lhs = java.math.BigInteger.valueOf(b3 - B[i1])
                .multiply(java.math.BigInteger.valueOf(M[i1] - M[i2]));
        java.math.BigInteger rhs = java.math.BigInteger.valueOf(B[i2] - B[i1])
                .multiply(java.math.BigInteger.valueOf(M[i1] - m3));
        return lhs.compareTo(rhs) <= 0;
    }

    private long eval(int idx, long x) {
        return M[idx] * x + B[idx];
    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n + 1], C = new long[n + 1];
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }

        M = new long[n + 1];
        B = new long[n + 1];
        head = 0;
        tail = 0;

        long[] dp = new long[n + 1];

        M[tail] = -C[0];
        B[tail] = dp[0] + (long) k * (C[n] - C[0]);
        tail++;

        for (int i = 1; i <= n; i++) {
            long x = P[i];
            while (tail - head >= 2 && eval(head + 1, x) <= eval(head, x)) head++;
            dp[i] = P[i] * C[i] + eval(head, x);

            if (i < n) {
                long m = -C[i];
                long b = dp[i] + (long) k * (C[n] - C[i]);
                while (tail - head >= 2 && bad(tail - 2, tail - 1, m, b)) tail--;
                M[tail] = m;
                B[tail] = b;
                tail++;
            }
        }
        return dp[n];
    }
}