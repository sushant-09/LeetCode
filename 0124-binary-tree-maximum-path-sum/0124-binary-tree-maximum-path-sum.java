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
    private int res;
    private int check(TreeNode root){
        if(root==null) return 0;
        int l=Math.max(0,check(root.left));
        int r=Math.max(0,check(root.right));
        res=Math.max(res,root.val+l+r);
        return root.val+Math.max(l,r);
    }
    public int maxPathSum(TreeNode root) {
        res=Integer.MIN_VALUE;
        check(root);
        return res;
    }
}