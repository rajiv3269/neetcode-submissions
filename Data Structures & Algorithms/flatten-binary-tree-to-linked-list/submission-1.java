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
    TreeNode prev = null;
    public void flatten(TreeNode root) {
        // the logic is reverse pre order
        // because we wanted to link the root to the last visited node

        dfs(root);
    }

    private void dfs(TreeNode root) {
        if (root == null)
            return;

        dfs(root.right);
        dfs(root.left);
        root.left = null;
        root.right = prev;
        prev = root;
    }
}
