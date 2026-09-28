class Solution {
    public int help(int i,int buy,int cap,int[]pr,int[][][]dp,int n){
        if(n==i || cap==0) return 0;
        if(dp[i][buy][cap]!=-1) return dp[i][buy][cap];
        int profit=0;
        if(buy==1){
          return dp[i][buy][cap]=Math.max(-pr[i]+help(i+1,0,cap,pr,dp,n),
                           0+help(i+1,1,cap,pr,dp,n));
        }
        return dp[i][buy][cap]=Math.max(pr[i]+help(i+1,1,cap-1,pr,dp,n),
                                        0+help(i+1,0,cap,pr,dp,n));
    }
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int[][][]dp=new int[n][2][3];
         for(int i=0;i<n;i++){
            for(int j=0;j<2;j++){
                Arrays.fill(dp[i][j],-1);
            }
         }
        
        return help(0,1,2,prices,dp,n);
    }
}