class Solution {
        public int help(int i,int buy,int[]price,int fee,int n,int[][]dp){
        if(i==n) return 0;
        if(dp[i][buy]!=-1)return dp[i][buy];
        int profit=0;
        if(buy==1){
            profit=Math.max(-price[i]+help(i+1,0,price,fee,n,dp),
                            0+help(i+1,1,price,fee,n,dp));
        }else{
            profit=Math.max(price[i]-fee+help(i+1,1,price,fee,n,dp),
                               0+help(i+1,0,price,fee,n,dp));
        }
        return dp[i][buy]=profit;
    }
    public int maxProfit(int[] prices, int fee) {
        int n=prices.length;
       int[][]dp=new int[n][2];
       for(int[]a:dp) Arrays.fill(a,-1);
       return help(0,1,prices,fee,n,dp); 
    }
}