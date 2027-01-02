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

public class Codec {
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if (root == null)
            return "null";
        String left = serialize(root.left);
        String right = serialize(root.right);
        return root.val + "," + left + "," + right; 
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        Queue<String> q = new LinkedList();
        String [] nodeString = data.split(",");
        for(String str : nodeString){
            q.offer(str);
        }
        return dfs(q);
    }

    private TreeNode dfs(Queue<String> q){
        if(q.size()==0) return null; // base condition
        String node = q.poll();
        if(node.equals("null")) return null;
        TreeNode root = new TreeNode(Integer.parseInt(node));
        root.left = dfs(q);
        root.right = dfs(q);
        return root;
    }
}
