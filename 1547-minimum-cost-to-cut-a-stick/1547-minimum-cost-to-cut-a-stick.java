class Solution {
    public int help(int i,int j,int[][]dp,int[]arr){
        if(i>j) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int mini=Integer.MAX_VALUE;
        for(int ind=i;ind<=j;ind++){
            int cost=arr[j+1]-arr[i-1]+
            help(i,ind-1,dp,arr)+
            help(ind+1,j,dp,arr);
            
            mini=Math.min(mini,cost);
        }
        return dp[i][j]=mini;
    }
    public int minCost(int n, int[] cuts) {
        int len=cuts.length;
        Arrays.sort(cuts);
        int []arr=new int[len+2];
        arr[0]=0;
        arr[len+1]=n;
        for(int i=0;i<len;i++){
            arr[i+1]=cuts[i];
        }
        int[][]dp=new int[len+1][len+1];
        for(int[]d:dp) Arrays.fill(d,-1);
        return help(1,len,dp,arr);
    }
}