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
    public List<List<Integer>> levelOrder(TreeNode root) {
        // since in BFS using Q at every level we will have exactly the nodes at that level
        // so iterate the q add it to temp list

        if (root == null)
            return new ArrayList();
        Queue<TreeNode> q = new LinkedList();
        q.offer(root);
        List<List<Integer>> res = new ArrayList();
        List<Integer> temp = null;

        while (!q.isEmpty()) {
            temp = new ArrayList();
            for (int i = q.size(); i > 0; i--) {
                TreeNode node = q.poll();
                if (node != null) {
                    q.offer(node.left);
                    q.offer(node.right);
                    temp.add(node.val);
                }
            }

            if (temp.size() > 0) {
                res.add(temp);
            }
        }
        return res;
    }
}
