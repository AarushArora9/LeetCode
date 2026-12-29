class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int pre[]=new int[n];
        for(int e[]:edges)
        pre[e[1]] |= 1<<e[0];
        int dp[]=new int [1<<n]; 
        Arrays.fill(dp,-1);
        dp[0]=0;       
        for(int i=0;i<1<<n;i++)
        {
            if(dp[i]==-1)
            continue;
            int t=Integer.bitCount(i)+1;
            for(int j=0;j<n;j++)
            {    
                if ((i & (1 << j)) != 0) continue;
                if ((pre[j] & i) != pre[j]) continue;        
                int mask= i | (1<<j);
                dp[mask]=Math.max(dp[mask],dp[i]+score[j]*t);
            }
        }
        return dp[(1<<n)-1];
    }
}
