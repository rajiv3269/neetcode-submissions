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
    public List<Integer> rightSideView(TreeNode root) {
        if (root == null)
            return new ArrayList<>();

        Queue<TreeNode> q = new LinkedList();
        q.offer(root);
        List<Integer> res = new ArrayList();

        while (!q.isEmpty()) {
            int qSize = q.size();
            for (int i = qSize; i > 0; i--) { // iterating from back since i know that last element is the right side of a level
                TreeNode node = q.poll();
                if (i == qSize) {
                    res.add(node.val); // since i am putting right element first so i know the last element will always be the right of that level
                }
                if (node.right != null)
                    q.offer(node.right);
                if (node.left != null)
                    q.offer(node.left);
            }
        }
        return res;
    }
}
