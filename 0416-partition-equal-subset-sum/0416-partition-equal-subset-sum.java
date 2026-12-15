class Solution {
    private boolean recur(int[] nums, int idx, int sum1, int sum2, int[][] dp){
        if(idx>=nums.length){
            return sum1==sum2;
        }
        if(dp[idx][sum1]!=-1){
            return dp[idx][sum1]==1;
        }
        boolean ans = recur(nums,idx+1,sum1+nums[idx],sum2,dp) || recur(nums,idx+1,sum1,sum2+nums[idx],dp);
        dp[idx][sum1] = ans?1:0;
        return ans;
    }
    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int i:nums){
            sum+=i;
        }
        if(sum%2==1) return false;
        int[][] dp = new int[nums.length][sum+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return recur(nums,0,0,0,dp);
    }
}