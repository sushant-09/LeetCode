class Solution {
    private int recur (int[] nums, int[] dp, int idx, int last){
        if(idx>last){
            return 0;
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        return dp[idx]=Math.max(recur(nums,dp,idx+1,last),nums[idx]+recur(nums,dp,idx+2,last));
    }
    public int rob(int[] nums) {
        int n=nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp,-1);
        int robFirst = nums[0] + recur(nums,dp,2,n-2);
        Arrays.fill(dp,-1);
        int leaveFirst = recur(nums,dp,1,n-1);
        return Math.max(robFirst,leaveFirst);
    }
}