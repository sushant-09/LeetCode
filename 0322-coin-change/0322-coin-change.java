class Solution {
    private int recur(int[] coins, int sum, int target, int[] dp){
        if(sum==target){
            return 0;
        }
        if(sum>target){
            return Integer.MAX_VALUE;
        }
        if(dp[sum]!=-1){
            return dp[sum];
        }
        int res=Integer.MAX_VALUE;
        for(int i=0; i<coins.length; i++){
            if(coins[i] > target-sum) continue;
            int pick=recur(coins,sum+coins[i],target,dp);
            if(pick==Integer.MAX_VALUE)
                continue;         
            res=Math.min(res,1+pick);
        }
        return dp[sum]=res;
    }
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount+1];
        Arrays.fill(dp,-1);
        int ans=recur(coins,0,amount,dp);
        return ans==Integer.MAX_VALUE?-1:ans;
    }
}