class Solution {
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        int[] dp1=new int[nums.length+1];
        int[] dp2=new int[nums.length+1];
        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);
        return Math.max(helper(0,nums.length-2,dp1,nums),helper(1,nums.length-1,dp2,nums));
    }

    public static int helper(int start,int end,int[] dp,int[] arr){
        if(start>end) return 0;
        if(dp[start]!=-1) return dp[start];
        int pick=arr[start]+helper(start+2,end,dp,arr);
        int skip=helper(start+1,end,dp,arr);
        return dp[start]=Math.max(pick,skip);
    }
}