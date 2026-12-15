class Solution {
    private void recur(int[] nums, int idx, List<Integer> subset, List<List<Integer>> subsets){
        if(idx==nums.length){
            subsets.add(new ArrayList<>(subset));
            return;
        }
        subset.add(nums[idx]);
        recur(nums,idx+1,subset,subsets);
        subset.remove(subset.size()-1);
        recur(nums,idx+1,subset,subsets);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> subset = new ArrayList<>();
        List<List<Integer>> subsets = new ArrayList<>();
        recur(nums,0,subset,subsets);
        return subsets;
    }
}