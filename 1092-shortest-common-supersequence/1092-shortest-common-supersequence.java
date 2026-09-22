class Solution {
            public int help(int i,int j,String s,String t,int[][]dp){
        if(i<0 || j<0) return 0;
        if(dp[i][j]!=-1) return dp[i][j];

        if(s.charAt(i)==t.charAt(j)){
            return dp[i][j]=1+help(i-1,j-1,s,t,dp);
        }
        return dp[i][j]=Math.max(help(i-1,j,s,t,dp),help(i,j-1,s,t,dp));
    }
    public String shortestCommonSupersequence(String str1, String str2) {
       int m=str1.length();
       int n=str2.length(); 

       int[][]dp=new int[m][n];
       for(int[]a:dp) Arrays.fill(a,-1);
       help(m-1,n-1,str1,str2,dp);

       int i=m-1,j=n-1;
       StringBuilder ans=new StringBuilder();
       while(i>=0 && j>=0){
         if(str1.charAt(i)==str2.charAt(j)){
            ans.append(str1.charAt(i));
            i--;
            j--;
         }
                             else if(i == 0) { 

                ans.append(str2.charAt(j)); 
                j--; 

            }
            else if(j == 0) {

                ans.append(str1.charAt(i));
                i--;

            }
         else if(dp[i-1][j]<dp[i][j-1]){
            ans.append(str2.charAt(j));
            j--;
         }
 
         else{
            ans.append(str1.charAt(i));
            i--;
         }
       }
       while(i>=0) {ans.append(str1.charAt(i));
       i--;}
       while(j>=0) {ans.append(str2.charAt(j));
       j--;}
       return ans.reverse().toString();
    }
}