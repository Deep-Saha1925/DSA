class Solution {
    public int getMoneyAmount(int n) {

        int[][] dp = new int[n + 2][n + 2];

        for (int len = 2; len <= n; len++) {

            for (int start = 1; start + len - 1 <= n; start++) {

                int end = start + len - 1;

                dp[start][end] = Integer.MAX_VALUE;

                for (int x = start; x <= end; x++) {

                    int left = dp[start][x - 1];
                    int right = dp[x + 1][end];

                    int cost = x + Math.max(left, right);

                    dp[start][end] = Math.min(dp[start][end], cost);
                }
            }
        }

        return dp[1][n];
    }
}