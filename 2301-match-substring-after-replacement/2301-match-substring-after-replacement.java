class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canMap = new boolean[128][128];
        for (char[] m : mappings) {
            canMap[m[0]][m[1]] = true;
        }
        int n = s.length();
        int m = sub.length();
        for (int i = 0; i + m <= n; i++) {
            boolean ok = true;
            for (int j = 0; j < m && ok; j++) {
                char sc = s.charAt(i + j);
                char pc = sub.charAt(j);
                if (sc != pc && !canMap[pc][sc]) {
                    ok = false;
                }
            }
            if (ok) {
                return true;
            }
        }
        return false;
    }
}
