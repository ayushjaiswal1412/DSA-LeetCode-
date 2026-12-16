class Solution {
    public boolean canPartition(int[] nums) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        if ((totalSum & 1)==1) {
            return false;
        }
        int target=totalSum/2;
        boolean[] dp=new boolean[target+1];
        dp[0]=true;
        for (int num:nums) {
            if (num>target) {
                continue;
            }
            for (int s=target;s>=num;s--) {
                if (dp[s-num]) {
                    dp[s]=true;
                }
            }
            if(dp[target]) {
                return true;
            }
        }
        return dp[target];
    }
}