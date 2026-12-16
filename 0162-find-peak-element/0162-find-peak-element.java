class Solution {
    public int findPeakElement(int[] nums) {
        int l=0, r=nums.length-2, res=0;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(nums[mid]<nums[mid+1]){
                res=mid+1;
                l=mid+1;
            }
            else{
                r=mid-1;
            }
        }
        return res;
    }
}