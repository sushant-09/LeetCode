class Solution {
    private int recur(int[] sums, int idx, int[] dp){
        if(idx>=sums.length){
            return 0;
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        return dp[idx] = Math.max(sums[idx]+recur(sums,idx+2,dp),recur(sums,idx+1,dp));
    }
    public int deleteAndEarn(int[] nums) {
        int[] sums=new int[10001];
        for(int i:nums){
            sums[i] += i;
        }
        int [] dp = new int[10001];
        Arrays.fill(dp,-1);
        return recur(sums,0,dp);
    }
}