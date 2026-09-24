class Solution {

    public boolean help(int i, int j, String s, String p, int[][] dp) {

        // Both are finished
        if (i < 0 && j < 0)
            return true;

        // Pattern finished but string remains
        if (j < 0 && i >= 0)
            return false;

        // String finished -> remaining pattern must be all '*'
        if (i < 0 && j >= 0) {
            for (int k = 0; k <= j; k++) {
                if (p.charAt(k) != '*')
                    return false;
            }
            return true;
        }

        if (dp[i][j] != -1)
            return dp[i][j] == 1;

        // Normal character or '?'
        if (p.charAt(j) == s.charAt(i) || p.charAt(j) == '?') {
            dp[i][j] = help(i - 1, j - 1, s, p, dp) ? 1 : 0;
            return dp[i][j] == 1;
        }

        // '*'
        if (p.charAt(j) == '*') {

            // '*' matches empty
            boolean notTake = help(i, j - 1, s, p, dp);

            // '*' matches current character
            boolean take = help(i - 1, j, s, p, dp);

            dp[i][j] = (take || notTake) ? 1 : 0;

            return dp[i][j] == 1;
        }

        dp[i][j] = 0;
        return false;
    }

    public boolean isMatch(String s, String p) {

        int m = s.length();
        int n = p.length();   // IMPORTANT

        int[][] dp = new int[m][n];

        for (int[] row : dp)
            Arrays.fill(row, -1);

        return help(m - 1, n - 1, s, p, dp);
    }
}