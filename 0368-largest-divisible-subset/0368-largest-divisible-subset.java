class Solution {
    public int help(int i,int[]nums,int[]dp,int[]parent){
        if(dp[i]!=-1) return dp[i];
        int best=1;
        parent[i]=i;
        for(int j=0;j<i;j++){
            if(nums[i]%nums[j]==0){
                int len=1+help(j,nums,dp,parent);
                if(len>best){
                    best=len;
                parent[i]=j;
                }
            }
        }
        return dp[i]=best;
    }
    public List<Integer> largestDivisibleSubset(int[] nums) {
     int n=nums.length;
     Arrays.sort(nums);
     int[]dp=new int[n];
     Arrays.fill(dp,-1);
     int bestL=0,bestEnd=0;
     int[]parent=new int[n];
     for(int i=0;i<n;i++){
        int length=help(i,nums,dp,parent);
        if(length>bestL){
            bestL=length;
            bestEnd=i;
        }

     }  
     List<Integer>ans=new ArrayList<>();
     while(parent[bestEnd]!=bestEnd){
        ans.add(nums[bestEnd]);
        bestEnd=parent[bestEnd];
     } 
     ans.add(nums[bestEnd]);
     Collections.reverse(ans);
     return ans;
    }
}