class Solution {
    public int help(int i,int t,int[][]dp,int[] nums){
        if(i==0){
        if(t==0 && nums[i]==0) return 2;
        if(t==0 || nums[i]==t) return 1;
        return 0;
        }
        if(dp[i][t]!=-1) return dp[i][t];
        int nottake=help(i-1,t,dp,nums);
        int take=0;
    if(t>=nums[i]){
        take=help(i-1,t-nums[i],dp,nums);

    }
    return dp[i][t]=take+nottake;
    }
    public int findTargetSumWays(int[] nums, int target) {
       int sum=0;
       int n=nums.length;
       for(int i:nums) sum+=i;
        if(sum < Math.abs(target))
            return 0;
       if((target+sum)%2!=0) return 0;
       int nt=(target+sum)/2;
       int[][]dp=new int[n][nt+1];
       for(int[]a:dp){
        Arrays.fill(a,-1);
       }

       return help(n-1,nt,dp,nums);

    }
}