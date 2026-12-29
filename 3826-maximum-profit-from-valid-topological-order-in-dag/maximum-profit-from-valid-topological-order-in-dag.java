
import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] prereq = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prereq[v] |= (1 << u);
        }

        int total = 1 << n;

        long[] dp = new long[total];

        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                if ((prereq[i] & mask) != prereq[i]) {
                    continue;
                }

                int newMask = mask | (1 << i);

                long profit = dp[mask] +
                              (long) score[i] * position;

                dp[newMask] = Math.max(dp[newMask], profit);
            }
        }

        return (int) dp[total - 1];
    }
}
