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
    class Info {
        boolean isbst;
        int min,max,sum;
        Info(boolean isbst, int min, int max, int sum){
            this.isbst=isbst;
            this.min=min;
            this.max=max;
            this.sum=sum;
        }
    }
    private Info recur(TreeNode root){
        if(root==null){
            return new Info(true,Integer.MAX_VALUE,Integer.MIN_VALUE,0);
        }
        Info left=recur(root.left);
        Info right=recur(root.right);
        if(left.isbst && right.isbst && left.max<root.val && right.min>root.val){
            int sum = root.val + left.sum + right.sum;
            res = Math.max(res,sum);
            int min = Math.min(root.val,left.min);
            int max = Math.max(root.val,right.max);
            return new Info(true,min,max,sum);
        }
        return new Info(false,0,0,0);
    }
    public int maxSumBST(TreeNode root) {
        res=0;
        recur(root);
        return res;
    }
}