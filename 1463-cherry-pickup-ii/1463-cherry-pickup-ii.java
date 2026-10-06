class Solution {
    public int help(int i, int j1, int j2, int m, int n,
                    int[][] grid, int[][][] dp) {

        if (j1 < 0 || j2 < 0 || j1 >= m || j2 >= m)
            return Integer.MIN_VALUE;

        if (dp[i][j1][j2] != -1)
            return dp[i][j1][j2];

        if (i == n - 1) {
            if (j1 == j2)
                return dp[i][j1][j2] = grid[i][j1];

            return dp[i][j1][j2] = grid[i][j1] + grid[i][j2];
        }

        int cur = (j1 == j2)
                ? grid[i][j1]
                : grid[i][j1] + grid[i][j2];

        int max = Integer.MIN_VALUE;

        for (int dj1 = -1; dj1 <= 1; dj1++) {
            for (int dj2 = -1; dj2 <= 1; dj2++) {

                int next = help(
                    i + 1,
                    j1 + dj1,
                    j2 + dj2,
                    m, n, grid, dp
                );

                max = Math.max(max, cur + next);
            }
        }

        return dp[i][j1][j2] = max;
    }

    public int cherryPickup(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[][][] dp = new int[n][m][m];

        for (int[][] a : dp)
            for (int[] b : a)
                Arrays.fill(b, -1);

        return help(0, 0, m - 1, m, n, grid, dp);
    }
}