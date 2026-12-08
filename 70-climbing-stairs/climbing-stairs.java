class Solution {
    public int climbStairs(int n) {
      int[] dp=new int[n+1];
      dp[0]=0;
      if(n==0) return 0;
      dp[1]=1;
      if(n==1) return 1;
      dp[2]=2;
      if(n==2) return 2;
      dp[3]=3;
      if(n==3) return 3;
      for(int i=4; i<=n; i++){
        dp[i]=dp[i-2]+dp[i-1];
      }  
      return dp[n];
    }
}