class Solution {
    public long appealSum(String s) {
        int[] lastSeen = new int[26];
        java.util.Arrays.fill(lastSeen, -1);
        long endingHere = 0;
        long total = 0;
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            endingHere += i - lastSeen[c];
            total += endingHere;
            lastSeen[c] = i;
        }
        return total;
        }
      }
        