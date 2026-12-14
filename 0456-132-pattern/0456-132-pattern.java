class Solution {
    public boolean find132pattern(int[] nums) {
        int n = nums.length;
        if(n < 3){
            return false;
        }
        int[] leftMin = new int[n];
        leftMin[0] = Integer.MAX_VALUE;
        for(int i=1; i<n; i++){
            leftMin[i] = Math.min(leftMin[i-1], nums[i-1]);
        }
        Deque<Integer> st = new ArrayDeque<>();
        st.push(nums[n-1]);
        for(int i=n-2; i>=1; i--){
            int middle=nums[i];
            int left=leftMin[i];
            while(!st.isEmpty() && st.peek()<=left){
                st.pop();
            }
            if(!st.isEmpty()){
                int right=st.peek();
                if(middle>right && right>left){
                    return true;
                }
            }
            st.push(middle);
        }
        return false;
    }
}