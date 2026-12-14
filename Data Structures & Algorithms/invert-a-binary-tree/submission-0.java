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
    public TreeNode invertTree(TreeNode root) {
        // First let's define the base case
        if(root == null){
            return null;
        }

        // Now we define the logic
        // We can solve this problem using DFS post-order or pre-order

        // We will swap the left and right children here
        TreeNode tmp = root.right;
        root.right = root.left;
        root.left = tmp;

        // traverse the left subtrees
        invertTree(root.left);
        // traverse the right subtrees
        invertTree(root.right);

        // we should return the root here
        return root;
    }
}
