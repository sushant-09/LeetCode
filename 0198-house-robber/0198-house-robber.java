class Solution {
    private int recur(int[] nums, int idx, int[] dp){
        if(idx>=nums.length){
            return 0;
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        return dp[idx]=Math.max(recur(nums,idx+2,dp)+nums[idx], recur(nums,idx+1,dp));
    }
    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp,-1);
        return recur(nums,0,dp);
    }
}