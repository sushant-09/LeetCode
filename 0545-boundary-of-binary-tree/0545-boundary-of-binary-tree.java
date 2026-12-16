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
    private boolean isleaf(TreeNode node){
        return node.left==null && node.right==null;
    }
    private void leftBoundary(TreeNode root, List<Integer> res){
        if(root==null || isleaf(root)) return;
        res.add(root.val);
        if(root.left!=null) leftBoundary(root.left,res);
        else leftBoundary(root.right,res);
    }
    private void leaves(TreeNode root, List<Integer> res){
        if(root==null) return;
        if(isleaf(root)){
            res.add(root.val);
            return;
        }
        leaves(root.left,res);
        leaves(root.right,res);
    }
    private void rightBoundary(TreeNode root, List<Integer> res){
        if(root==null || isleaf(root)) return;
        if(root.right != null) rightBoundary(root.right, res);
        else rightBoundary(root.left,res);
        res.add(root.val);
    }
    public List<Integer> boundaryOfBinaryTree(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if(root==null) return res;
        res.add(root.val);
        leftBoundary(root.left,res);
        leaves(root.left,res);
        leaves(root.right,res);
        rightBoundary(root.right,res);
        return res;
    }
}