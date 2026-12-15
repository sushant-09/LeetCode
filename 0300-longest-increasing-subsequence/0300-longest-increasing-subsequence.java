class Solution {
    private int recur(int[] nums, int idx, int last, int[][] dp){
        if(idx==nums.length){
            return 0;
        }
        if(dp[idx][last+1] != -1){
            return dp[idx][last+1];
        }
        int pick=Integer.MIN_VALUE;
        if(last==-1 || nums[idx]>nums[last]){
            pick = 1+recur(nums,idx+1,idx,dp);
        }
        int notPick = recur(nums,idx+1,last,dp);
        return dp[idx][last+1]=Math.max(pick,notPick);
    }
    public int lengthOfLIS(int[] nums) {
        int[][] dp = new int[nums.length][nums.length+1];
        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
        return recur(nums,0,-1,dp);
    }
}