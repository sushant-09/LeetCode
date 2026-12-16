class Solution {
    public int search(int[] nums, int target) {
        int n=nums.length;
        int l=0, r=n-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(target==nums[mid]) return mid;
            if(nums[mid]<nums[n-1]){
                if(target>nums[mid] && target<=nums[n-1]){
                    l=mid+1;
                } else{
                    r=mid-1;
                }
            } else{
                if(target<nums[mid] && target>=nums[0]){
                    r=mid-1;
                } else{
                    l=mid+1;
                }
            }
        }
        return -1;
    }
}