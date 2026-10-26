class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder ans=new StringBuilder();
        int cnt=0;
        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            if(a=='(') cnt++;
            if(cnt>1) ans.append(a);
            if(a==')') cnt--;
        }
        return ans.toString();
    }
}