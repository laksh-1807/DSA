class Solution {
    public int solve(String s, int i, boolean tight, int count,int[][][] dp) {
        if (i == s.length()) return count;
        int ans = 0;
        int limit = 9;
        int t = tight ? 1 : 0;
        if (dp[i][count][t] != -1) {
            return dp[i][count][t];
        }
        if (tight) {
            limit = s.charAt(i) - '0';
        }
        for (int j = 0; j <= limit; j++) {
            boolean newtight = tight && j == limit;
            int newCount = count;
            if (j == 1) {
                newCount++;
            }
            ans += solve(s, i + 1, newtight, newCount,dp);
        }
        return dp[i][count][t] = ans;
    }
    public int countDigitOne(int n) {
        String s = String.valueOf(n);
        int[][][] dp = new int[s.length()+1][s.length()+1][2];
        for (int i = 0; i <= s.length(); i++) {
            for (int j = 0; j <= s.length(); j++) {
                for (int k = 0; k < 2; k++) {
                    dp[i][j][k] = -1;
                }
            }
        }
        return solve(s, 0, true, 0,dp);
    }
}
