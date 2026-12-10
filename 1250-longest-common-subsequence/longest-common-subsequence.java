class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        StringBuilder a=new StringBuilder(text1);
        StringBuilder b=new StringBuilder(text2);
        int m=a.length();
        int n=b.length();
        int[][] dp=new int[m+1][n+1];
        for(int[] row : dp){
            Arrays.fill(row,-1);
        }
        return lcs(m,n,a,b,dp);
    }
    public static int lcs(int m,int n,StringBuilder a,StringBuilder b,int[][] dp){
        if(m==0 || n==0) return 0;
        if(dp[m][n]!=-1) return dp[m][n];
        if(a.charAt(m-1)==b.charAt(n-1)) return dp[m][n]=1+lcs(m-1,n-1,a,b,dp);
        return dp[m][n]=Math.max(lcs(m-1,n,a,b,dp),lcs(m,n-1,a,b,dp));
    }
}