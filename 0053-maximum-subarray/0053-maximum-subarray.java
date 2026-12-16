class Solution {
    public int maxSubArray(int[] nums) {
        int res=Integer.MIN_VALUE, sum=0;
        for(int i=0; i<nums.length; i++){
            sum+=nums[i];
            res=Math.max(res,sum);
            sum=Math.max(sum,0);
        }
        return res;
    }
}