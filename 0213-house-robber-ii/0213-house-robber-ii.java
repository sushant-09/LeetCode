class Solution {
    private int recur(int[] nums, int i,int[] dp, int last){
        if(i>last){
            return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        int a = nums[i] + recur(nums,i+2,dp,last);
        int b = recur(nums,i+1,dp,last);
        return dp[i]=Math.max(a,b);
    }
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        int n=nums.length;
        int dp[]=new int[n];
        Arrays.fill(dp,-1);
        recur(nums,0,dp,n-2);
        int a =dp[0];
        Arrays.fill(dp,-1);
        recur(nums,1,dp,n-1);
        int b=dp[1];
        return Math.max(a,b);
    }
}