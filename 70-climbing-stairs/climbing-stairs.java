class Solution {
    public int climbStairs(int n) {
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        return helper(dp,n,0);
    }
    public static int helper(int[] dp,int n,int i){
        if(n==0 || n==1) return 1;
        if(dp[i]!=-1) return dp[i];
        return dp[i]=helper(dp,n-1,i+1)+helper(dp,n-2,i+2);
    }
}