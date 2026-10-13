class Solution {
    public int help(int i,int j,int[]arr,int[][]dp){
        if(i>j) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int maxi=0;
        for(int ind=i;ind<=j;ind++){
            int cost=arr[i-1]*arr[ind]*arr[j+1]+help(i,ind-1,arr,dp)+help(ind+1,j,arr,dp);
            maxi=Math.max(maxi,cost);
        }
        return dp[i][j]=maxi;

    }
    public int maxCoins(int[] nums) {
    int len=nums.length;
    int[]arr=new int[len+2];
    arr[0]=1;
    arr[len+1]=1;
    for(int i=0;i<len;i++){
        arr[i+1]=nums[i];
    }
    int[][]dp=new int[len+1][len+1];
    for(int[]a:dp) Arrays.fill(a,-1);
    return help(1,len,arr,dp);
    }
}