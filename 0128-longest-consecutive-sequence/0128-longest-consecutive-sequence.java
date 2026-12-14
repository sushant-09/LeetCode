class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int i:nums){
            set.add(i);
        }
        int count=1, res=0;
        for(int i=0; i<nums.length; i++){
            if(set.contains(nums[i]-1)){
                continue;
            }
            int n=nums[i];
            while(set.contains(n+1)){
                set.remove(n);
                count++;
                n++;
            }
            res=Math.max(res,count);
            count=1;
        }
        return res;
    }
}