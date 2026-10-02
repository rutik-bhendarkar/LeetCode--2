class Solution {
    public int help(int i,int prev,int[]num,int[][]dp,int n){
        if(i==n) return  0;
        if(dp[i][prev+1]!=-1) return dp[i][prev+1];
        int notkake=0+help(i+1,prev,num,dp,n);
        int take=0;
        if(prev==-1 || num[i]>num[prev]){
         take=1+help(i+1,i,num,dp,n);
        }
        return dp[i][prev+1]=Math.max(take,notkake);
    }
    public int lengthOfLIS(int[] nums) {
     int n=nums.length;
     int[][]dp=new int[n][n+1];
     for(int[]a:dp) Arrays.fill(a,-1);
     return help(0,-1,nums,dp,n);
    }
}