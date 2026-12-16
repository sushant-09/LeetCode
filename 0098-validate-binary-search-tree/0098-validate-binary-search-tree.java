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
    private boolean validate(TreeNode root, long minval, long maxval){
        if(root==null) return true;
        if(root.val<=minval || root.val>=maxval) return false;
        return validate(root.left,minval,root.val) && validate(root.right,root.val,maxval);
    }
    public boolean isValidBST(TreeNode root) {
        long minval = Long.MIN_VALUE, maxval=Long.MAX_VALUE;
        return validate(root,minval,maxval);
    }
}