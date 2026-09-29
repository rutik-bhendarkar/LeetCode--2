class Solution {
    public int help(int i,int buy,int k,int[] pr,int[][][]dp,int n){
        if(i==n ||k==0)return 0;
        if(dp[i][buy][k]!=-1) return dp[i][buy][k];
        int profit=0;
        if(buy==1){
            profit=Math.max(-pr[i]+help(i+1,0,k,pr,dp,n),
                             0+help(i+1,1,k,pr,dp,n));
        }else{
            profit=Math.max(pr[i]+help(i+1,1,k-1,pr,dp,n),
                              0+help(i+1,0,k,pr,dp,n));
        }
        return dp[i][buy][k]=profit;
    }
    public int maxProfit(int k, int[] prices) {
       int n=prices.length;
       int[][][]dp=new int[n][2][k+1];
       for(int i=0;i<n;i++){
        for(int j=0;j<2;j++){
            Arrays.fill(dp[i][j],-1);
        }
       } 
       return help(0,1,k,prices,dp,n);
    }
}