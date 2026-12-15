class Solution {
    private int recur(int[] sums, int target, int idx, int sum){
        if(idx==sums.length){
            if(sum==target){
                return 1;
            }
            return 0;
        }
        return recur(sums,target,idx+1,sum+sums[idx]) + recur(sums,target,idx+1,sum-sums[idx]);
    }
    public int findTargetSumWays(int[] nums, int target) {
        return recur(nums,target,0,0);
    }
}