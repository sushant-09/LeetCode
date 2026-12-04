class Solution {
    private int recur(int[] nums, int i,int[] dp){
        if(i>=nums.length){
            return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        int a = nums[i] + recur(nums,i+2,dp);
        int b = recur(nums,i+1,dp);
        return dp[i]=Math.max(a,b);
    }
    public int rob(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }
        int n=nums.length;
        int dp[] = new int[n];
        Arrays.fill(dp,-1);
        recur(nums,0,dp);
        return dp[0];
    }
}