class Solution {
    public boolean check(String s1,String s2){
       if(s1.length() != s2.length() + 1)
            return false;
        int i=0;
        int j=0;
        while(i<s1.length()&&j<s2.length()){
            if(s1.charAt(i)==s2.charAt(j)){
                i++;
                j++;
            }else{
                i++;
            }
        }
        return s2.length()==j;
    }
    public int help(int i,String[]word,int[]dp){
        if(dp[i]!=-1) return dp[i];
        int best=1;
        for(int j=0;j<i;j++){
            if(check(word[i],word[j])){
             int len=1+help(j,word,dp);
             best = Math.max(best, len);
            }
        }
        return dp[i]=best;
    }
    public int longestStrChain(String[] words) {
       int n=words.length;
       Arrays.sort(words,(a,b)->a.length()-b.length());
       int[]dp=new int[n];
       Arrays.fill(dp,-1);
       int ans=0;
       for(int i=0;i<n;i++){
        ans=Math.max(ans,help(i,words,dp));

       }
       return ans; 
    }
}