class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }
        int[] incEnd = new int[n];
        incEnd[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                incEnd[i] = incEnd[i - 1] + 1;
            } else {
                incEnd[i] = 1;
            }
            ans = Math.max(ans, incEnd[i]);
        }
        int[] incStart = new int[n];
        incStart[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                incStart[i] = incStart[i + 1] + 1;
            } else {
                incStart[i] = 1;
            }
        }
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                ans = Math.max(ans, incEnd[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, incStart[i + 1] + 1);
            }
            if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, incEnd[i - 1] + 1 + incStart[i + 1]);
            }
        }
        return ans;
    }
}