class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] edge : edges) {
            pre[edge[1]] |= 1 << edge[0];
        }
        int size = 1 << n;
        int[] dp = new int[size];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == -1) continue;
            int pos = Integer.bitCount(mask) + 1;
            int available = (size - 1) ^ mask;
            while (available != 0) {
                int bit = available & -available;
                available -= bit;
                int node = Integer.numberOfTrailingZeros(bit);
                if ((mask & pre[node]) == pre[node]) {
                    int next = mask | bit;
                    dp[next] = Math.max(dp[next], dp[mask] + score[node] * pos);
                }
            }
        }
        return dp[size - 1];
    }
}