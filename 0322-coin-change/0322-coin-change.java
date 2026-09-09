class Solution {
    public int help(int ind,int amount,int[][]dp,int[]paisa){
        if(ind==0){
            if(amount%paisa[ind]==0) return amount/paisa[ind];
            return 1000000;
        }
        if(dp[ind][amount]!=-1) return dp[ind][amount];
        int nottake=help(ind-1,amount,dp,paisa);
        int take=Integer.MAX_VALUE;
        if(paisa[ind]<=amount){
            take=1+help(ind,amount-paisa[ind],dp,paisa);
        }
        return dp[ind][amount]=Math.min(take,nottake);

    }
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;

      int[][]dp=new int[n][amount+1];
      for(int[]a:dp) Arrays.fill(a,-1);
      int ans= help(n-1,amount,dp,coins);
     return ans >= 1000000 ? -1 : ans;
    }
}