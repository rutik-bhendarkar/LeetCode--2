class Solution {
    public int help(int i,int j,String s,String t,int[][]dp){
        if(i<0 || j<0) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        if(s.charAt(i)==t.charAt(j)){
          return  dp[i][j]=1+help(i-1,j-1,s,t,dp);
             
        }
        return dp[i][j]=Math.max(help(i-1,j,s,t,dp),help(i,j-1,s,t,dp));
    }
    public int lcp(String s){
        String t=new StringBuilder(s).reverse().toString();
        int m=s.length();
        int[][]dp=new int[m+1][m+1];
        for(int[]a:dp) Arrays.fill(a,-1);
        return help(m-1,m-1,s,t,dp);
    }
    public int minInsertions(String s) {
     return s.length()-lcp(s);   
    }
}