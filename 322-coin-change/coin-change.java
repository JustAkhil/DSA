class Solution {
    public int coinChange(int[] coins, int amount) {
        if(amount==0) return 0;
        int n=coins.length;
        int[][] dp=new int[n+1][amount+1];
        for(int[] row : dp) Arrays.fill(row,-1);
        int ans= (int) helper(0,amount,coins,dp);
        return ans==Integer.MAX_VALUE ? -1 : ans;
    }
    public static long helper(int i,int amount,int[] coins,int[][] dp){
        if(i==coins.length){
            if(amount==0) return 0;
            else return Integer.MAX_VALUE;
        }
        if(dp[i][amount]!=-1) return dp[i][amount];
        long skip=helper(i+1,amount,coins,dp);
        if(amount<coins[i]) return dp[i][amount]=(int)skip;
        long pick=1+helper(i,amount-coins[i],coins,dp);
        return dp[i][amount]=(int)Math.min(pick,skip);
    }
}