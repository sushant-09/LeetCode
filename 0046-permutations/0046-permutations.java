class Solution {
    private void recur(int[] nums, List<Integer> perm, List<List<Integer>> perms, boolean[] visited){
        if(perm.size()==nums.length){
            perms.add(new ArrayList<>(perm));
            return;
        }
        for(int i=0; i<nums.length; i++){
            if(visited[i]){
                continue;
            }
            perm.add(nums[i]);
            visited[i]=true;
            recur(nums,perm,perms,visited);
            perm.remove(perm.size()-1);
            visited[i]=false;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<Integer> perm = new ArrayList<>();
        List<List<Integer>> perms = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];
        recur(nums,perm,perms,visited);
        return perms;
    }
}