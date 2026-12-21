class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        Boolean[][][] dp = new Boolean[41][41][2001];
        return solve(s1, s2, 0, 0, 1000, dp);
    }

    private boolean solve(String s1, String s2, int i, int j,
                          int diff, Boolean[][][] dp) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 1000;
        }

        if (dp[i][j][diff] != null) {
            return dp[i][j][diff];
        }

        boolean ans = false;

        int num = 0;

        for (int k = i; k < Math.min(i + 3, s1.length()); k++) {
            if (!Character.isDigit(s1.charAt(k))) break;

            num = num * 10 + (s1.charAt(k) - '0');

            if (solve(s1, s2, k + 1, j, diff + num, dp)) {
                return dp[i][j][diff] = true;
            }
        }

        num = 0;

        for (int k = j; k < Math.min(j + 3, s2.length()); k++) {
            if (!Character.isDigit(s2.charAt(k))) break;

            num = num * 10 + (s2.charAt(k) - '0');

            if (solve(s1, s2, i, k + 1, diff - num, dp)) {
                return dp[i][j][diff] = true;
            }
        }

        if (diff > 1000 && j < s2.length() &&
            !Character.isDigit(s2.charAt(j))) {

            ans = solve(s1, s2, i, j + 1, diff - 1, dp);

        } else if (diff < 1000 && i < s1.length() &&
                   !Character.isDigit(s1.charAt(i))) {

            ans = solve(s1, s2, i + 1, j, diff + 1, dp);

        } else if (diff == 1000 && i < s1.length() &&
                   j < s2.length() &&
                   !Character.isDigit(s1.charAt(i)) &&
                   !Character.isDigit(s2.charAt(j)) &&
                   s1.charAt(i) == s2.charAt(j)) {

            ans = solve(s1, s2, i + 1, j + 1, diff, dp);
        }

        return dp[i][j][diff] = ans;
    }
}