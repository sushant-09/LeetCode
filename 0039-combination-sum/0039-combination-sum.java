class Solution {
    private void recur(int[] candidates, int target, int sum, int idx, List<Integer> comb, List<List<Integer>> combs){
        if(sum==target){
            combs.add(new ArrayList<>(comb));
            return;
        }
        if(idx==candidates.length || sum>target){
            return;
        }
        sum += candidates[idx];
        comb.add(candidates[idx]);
        recur(candidates,target,sum,idx,comb,combs);
        sum -= candidates[idx];
        comb.remove(comb.size()-1);
        recur(candidates,target,sum,idx+1,comb,combs);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> comb = new ArrayList<>();
        List<List<Integer>> combs = new ArrayList<>();
        recur(candidates,target,0,0,comb,combs);
        return combs;
    }
}