class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<Integer> st = new ArrayDeque<>();
        int n=heights.length;
        int[] left = new int[n], right = new int[n];
        for(int i=0; i<n; i++){
            int curr=heights[i];
            while(!st.isEmpty() && curr<=heights[st.peek()]){
                st.pop();
            }
            left[i]=st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        st.clear();
        for(int i=n-1; i>=0; i--){
            int curr=heights[i];
            while(!st.isEmpty() && curr<=heights[st.peek()]){
                st.pop();
            }
            right[i]=st.isEmpty()?n:st.peek();
            st.push(i);
        }
        int maxArea=0;
        for(int i=0; i<n; i++){
            int area = heights[i] * (right[i]-left[i]-1);
            maxArea=Math.max(area,maxArea);
        }
        return maxArea;
    }
}