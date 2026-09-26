class Solution {
    public int help(int i,int buy,int[]pr,int n,int[][]dp){
        if(i==n) return 0;
        if(dp[i][buy]!=-1) return dp[i][buy];
         
         int profit=0;
        if(buy==1){
         profit=Math.max(-pr[i]+help(i+1,0,pr,n,dp),
                           0+help(i+1,1,pr,n,dp));
        }else{
          profit=Math.max(pr[i]+help(i+1,1,pr,n,dp),
                        0+help(i+1,0,pr,n,dp));

        }
        return dp[i][buy]=profit;
    }
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int[][]dp=new int[n+1][2];
        for(int []i:dp) Arrays.fill(i,-1);
      return help(0,1,prices,n,dp);  
    }
}