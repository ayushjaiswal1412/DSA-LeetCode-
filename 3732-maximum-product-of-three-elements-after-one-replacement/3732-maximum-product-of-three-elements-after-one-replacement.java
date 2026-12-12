class Solution {
    public long maxProduct(int[] nums) {
        final long LIMIT = 100_000L;
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;
        long max3 = Long.MIN_VALUE;
        long min1 = Long.MAX_VALUE;
        long min2 = Long.MAX_VALUE;
        for (int val : nums) {
            long x = val;
            if (x >= max1) {
                max3 = max2;
                max2 = max1;
                max1 = x;
            } else if (x >= max2) {
                max3 = max2;
                max2 = x;
            } else if (x > max3) {
                max3 = x;
            }
            if (x <= min1) {
                min2 = min1;
                min1 = x;
            } else if (x < min2) {
                min2 = x;
            }
        }
        long cand1 = max1 * max2 * LIMIT;
        long cand2 = min1 * min2 * LIMIT;
        long cand3 = max1 * min1 * (-LIMIT);
        long cand4 = max1 * max2 * max3;
        return Math.max(Math.max(cand1, cand2), Math.max(cand3, cand4));
    }
}