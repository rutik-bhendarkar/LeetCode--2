class Solution {
    public int help(int i,int buy,int[]pr,int[][]dp,int n){
        if(i>=n) return  0;
        if(dp[i][buy]!=-1) return dp[i][buy];
        int profit=0;
        if(buy==1){
            profit=Math.max(-pr[i]+help(i+1,0,pr,dp,n),
                              0+help(i+1,1,pr,dp,n));
        }else{
            profit=Math.max(pr[i]+help(i+2,1,pr,dp,n),
                            0+help(i+1,0,pr,dp,n));
        }
        return dp[i][buy]=profit;
    }
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int[][]dp=new int[n][2];
        for(int[]a:dp) Arrays.fill(a,-1);
        return  help(0,1,prices,dp,n);
    }
}