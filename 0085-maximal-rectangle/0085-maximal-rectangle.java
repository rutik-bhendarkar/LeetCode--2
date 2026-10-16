class Solution {
        public int largestRectangleArea(int[]height){
        int n=height.length;
        Stack<Integer> st=new Stack<>();
        int maxA=0;
        for(int i=0;i<=n;i++){
            while(!st.isEmpty()&& (i==n||height[st.peek()]>=height[i])){
                int h=height[st.pop()];
                int width=0;
                if(st.isEmpty())
                    width=i;
                else
                    width=i-st.peek()-1;
                maxA=Math.max(maxA,width*h);
            }
            if(i<n) st.push(i);
        }
        return maxA;
    }
    public int maximalRectangle(char[][] matrix) {
             int maxArea=0;
        int n=matrix.length;
        int m=matrix[0].length;
        int[]height=new int[m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]=='1') height[j]++;
                else height[j]=0;
            }
            maxArea=Math.max(maxArea,largestRectangleArea(height));
                
        }
        return maxArea;  
    }
}