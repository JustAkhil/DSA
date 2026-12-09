class Solution {
    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        int n=nums.size();
        int[][] dp=new int[n+1][target+1];
        for(int[] row : dp){
            Arrays.fill(row,-1);
        }
        int ans=(int)helper(0,dp,nums,target);
        return ans==Integer.MIN_VALUE ? -1 : ans;
    }
    public static long helper(int i,int[][] dp,List<Integer>nums,int target){
        if(target==0) return 0;
        if(i==nums.size()) return Integer.MIN_VALUE;
        if(dp[i][target] != -1) return dp[i][target];
        long skip=helper(i+1,dp,nums,target);
        if(target<nums.get(i)) return dp[i][target]=(int)skip;
        long pick=helper(i+1,dp,nums,target-nums.get(i));
        if(pick != Integer.MIN_VALUE) {
            pick = 1 + pick;
        }
        return dp[i][target]=(int)Math.max(pick,skip);
    }
}