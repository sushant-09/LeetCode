/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {

    record Pair(TreeNode node,long idx){}

    public int widthOfBinaryTree(TreeNode root) {
        if(root==null) return 0;
        Queue<Pair> q = new ArrayDeque<>();
        q.offer(new Pair(root,0));
        long res=0;
        while(!q.isEmpty()){
            int s=q.size();
            long start=q.peek().idx();
            long last=0, first=0;
            for(int i=0; i<s; i++){
                Pair curr = q.poll();
                TreeNode node = curr.node();
                long idx = curr.idx();
                if(i==0) start=idx;
                if(i==s-1) last=idx;
                idx-=start;
                if(node.left!=null) q.offer(new Pair(node.left,2*idx+1));
                if(node.right!=null) q.offer(new Pair(node.right,2*idx+2));
            }
            res=Math.max(res,last-start+1);
        }
        return (int)res;
    }
}