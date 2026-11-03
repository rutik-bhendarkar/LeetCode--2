class Solution {
    public int maxDepth(String s) {
        int depth=0,maxi=0;
        for(int i=0;i<s.length();i++){
            char node=s.charAt(i);
            if(node=='(') depth++;
            if(node==')') depth--;
            maxi=Math.max(maxi,depth);
        }
        return maxi;
    }
}