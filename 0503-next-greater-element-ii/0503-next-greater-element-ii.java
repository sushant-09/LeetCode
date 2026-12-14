class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        int [] res = new int [n];
        n=2*n;
        Deque<Integer> st = new ArrayDeque<>();
        for(int i=n-1; i>=0; i--){
            int idx=i%nums.length;
            int curr = nums[idx];
            while(!st.isEmpty() && curr >= st.peek()){
                st.pop();
            }
            res[idx] = st.isEmpty()?-1:st.peek();
            st.push(curr);
        }
        return res;
    }
}