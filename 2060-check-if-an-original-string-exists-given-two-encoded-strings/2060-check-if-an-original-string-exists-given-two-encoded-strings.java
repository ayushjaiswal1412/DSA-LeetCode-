class Solution {
    private static final int OFFSET = 1000;
    private String s1;
    private String s2;
    private int m;
    private int n;
    private Boolean[][][] memo;
    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.m = s1.length();
        this.n = s2.length();
        this.memo = new Boolean[m + 1][n + 1][OFFSET * 2 + 1];
        return dfs(0, 0, 0);
    }
    private boolean dfs(int i, int j, int diff) {
        if (i == m && j == n) {
            return diff == 0;
        }
        int dIdx = diff + OFFSET;
        if (dIdx < 0 || dIdx >= memo[0][0].length) {
            return false;
        }
        if (memo[i][j][dIdx] != null) {
            return memo[i][j][dIdx];
        }
        boolean ans = false;
        if (i < m && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < m && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    ans = true;
                    break;
                }
            }
        }
        else if (j < n && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    ans = true;
                    break;
                }
            }
        }
        else if (diff > 0 && j < n) {
            ans = dfs(i, j + 1, diff - 1);
        }
        else if (diff < 0 && i < m) {
            ans = dfs(i + 1, j, diff + 1);
        }
        else if (diff == 0 && i < m && j < n && s1.charAt(i) == s2.charAt(j)) {
            ans = dfs(i + 1, j + 1, 0);
        }
        memo[i][j][dIdx] = ans;
        return ans;
    }
}
