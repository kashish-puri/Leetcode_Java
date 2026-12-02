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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode k1, TreeNode k2) {
        if(k1.val < root.val && k2.val < root.val){
          return lowestCommonAncestor(root.left, k1, k2);
        }
        if(k1.val > root.val && k2.val > root.val){
          return lowestCommonAncestor(root.right, k1, k2);
        }
        return root;
    }
}