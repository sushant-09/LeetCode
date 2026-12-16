/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode inorderSuccessor(TreeNode root, TreeNode p) {
/* There are only two cases while traversing from the root.
- root.val <= p.val → The successor must lie in the right subtree.
- root.val > p.val → The current root is a potential successor. Explore the left subtree to find a smaller valid candidate.
*/
        TreeNode res=null, curr=root;
        while(curr!=null){
            if(p.val<curr.val){
                res=curr;
                curr=curr.left;
            }
            else{
                curr=curr.right;
            }
        }
        return res;
    }
}