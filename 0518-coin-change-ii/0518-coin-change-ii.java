class Solution {

    public int help(int i,int am,int[]coin,int[][]dp){
        if(i==0){
            if(am%coin[i]==0) return 1;
            return 0;
        }
        if(dp[i][am]!=-1) return dp[i][am];
        int nottake=help(i-1,am,coin,dp);
        int take=0;
        if(am>=coin[i]){
            take=help(i,am-coin[i],coin,dp);
        }

      return  dp[i][am]=(take+nottake);

    }
    public int change(int amount, int[] coins) {
       int n=coins.length;
       int[][]dp=new int[n][amount+1];
for(int[]a:dp)
        Arrays.fill(a,-1);

       return help(n-1,amount,coins,dp); 
    }
}