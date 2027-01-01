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
    boolean isValid = true;
    public boolean isValidBST(TreeNode root) {
        dfs(root, Long.MIN_VALUE, Long.MAX_VALUE);
        return isValid;
    }

    private void dfs(TreeNode root, Long low, Long high) {
        if (root == null)
            return;
        if (root.val >= high || root.val <= low) {
            isValid = false;
            return;
        }
        dfs(root.left, low, (long)root.val);
        dfs(root.right, (long)root.val, high);
    }
}
