class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pred = new int[n];
        for(int[] e : edges){
            pred[e[1]] |= 1 << e[0];
        }

        int full = (1<<n) -1;
        int[] dp = new int[1<<n];
        java.util.Arrays.fill(dp, -1);
        dp[0]=0;

        for( int mask =0; mask<= full; mask++){
            if(dp[mask] < 0)
                continue;
            int pos= Integer.bitCount(mask)+1;

            for( int i =0; i<n; i++){
                int bit = 1 << i;
                if( (mask & bit )!=0)
                    continue;
                if( (pred[i] & mask) != pred[i])
                    continue;

                int next = mask | bit;
                dp[next] = Math.max(dp[next], dp[mask] + score[i] * pos);        
            }    
        }
        return dp[full];
    }
}