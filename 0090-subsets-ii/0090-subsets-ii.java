class Solution {
    private void recur(int[] nums, int idx, List<List<Integer>> subsets, List<Integer> subset){
        if(idx==nums.length){
            subsets.add(new ArrayList<>(subset));
            return;
        }
        subset.add(nums[idx]);
        recur(nums,idx+1,subsets,subset);
        subset.remove(subset.size()-1);
        while(idx+1<nums.length && nums[idx+1]==nums[idx]){
            idx++;
        }
        recur(nums,idx+1,subsets,subset);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<Integer> subset = new ArrayList<>();
        List<List<Integer>> subsets = new ArrayList<>();
        recur(nums,0,subsets,subset);
        return subsets;
    }
}