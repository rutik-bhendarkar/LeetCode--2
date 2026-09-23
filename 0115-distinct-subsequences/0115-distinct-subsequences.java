class Solution {
    public int help(int i,int j,int[][]dp,String s,String t){
        if(j<0) return 1;
        if(i<0) return 0;
        if(dp[i][j]!=-1) return dp[i][j];

        if(s.charAt(i)==t.charAt(j)){
            return dp[i][j]=(help(i-1,j-1,dp,s,t)+help(i-1,j,dp,s,t));
        }
        return dp[i][j]=help(i-1,j,dp,s,t);

    }
    public int numDistinct(String s, String t) {
        int m=s.length();
        int n=t.length();
        int[][]dp=new int[m][n];
        for(int[]a:dp) Arrays.fill(a,-1);
        return help(m-1,n-1,dp,s,t);
    }
}