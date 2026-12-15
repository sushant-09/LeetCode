class Solution {
    private void recur(int[] candidates, int target, int sum, int idx, List<Integer> comb, List<List<Integer>> combs){
        if(sum==target){
            combs.add(new ArrayList<>(comb));
            return;
        }
        if(idx==candidates.length || sum>target){
            return;
        }
        comb.add(candidates[idx]);
        recur(candidates,target,sum+candidates[idx],idx+1,comb,combs);
        comb.remove(comb.size()-1);
        while(idx+1<candidates.length && candidates[idx]==candidates[idx+1]){
            idx++;
        }
        recur(candidates,target,sum,idx+1,comb,combs);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<Integer> comb = new ArrayList<>();
        List<List<Integer>> combs = new ArrayList<>();
        recur(candidates,target,0,0,comb,combs);
        return combs;
    }
}