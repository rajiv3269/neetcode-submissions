/**
 * public static class TreeNode {
 *     int val;
 *     TreeNode left, right;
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
    Queue<TreeNode> q = new LinkedList<>();
    Set<TreeNode> visited = new HashSet<>();
    Map<TreeNode, TreeNode> parentMap = new HashMap<>();
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        // damn good
        //  from a particular target we ahve to find nodes which are k distance away including down
        //  and up from the target. since we know we cant traverse back in a tree so we need to
        //  store the parent of each node to traverse upward.Intuition is to use level order right.
        //  that make sense . and due to the same reason we maintains visited node like graph since
        //  this problem needs it

        // Step1 : create the parent Map of each node
        if (root == null)
            return new ArrayList<>();
        List<Integer> res = new ArrayList<>();
        dfsParentMap(root, parentMap);
        // do a level/Bfs traversal from target
        q.offer(target); // srart exploring from the tareget node
        return bfs(root, k, res);
    }

    private List<Integer> bfs(TreeNode root, int k, List<Integer> res) {
        while (!q.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            int qSize = q.size();
            for (int i = 0; i < qSize; i++) {
                TreeNode node = q.poll();
                visited.add(node);
                if (k == 0) {
                    res.add(node.val);
                }
                if (parentMap.containsKey(node) && !visited.contains(parentMap.get(node))) {
                    q.offer(parentMap.get(node));
                }
                if (node.left != null && !visited.contains(node.left)) {
                    q.offer(node.left);
                }
                if (node.right != null && !visited.contains(node.right)) {
                    q.offer(node.right);
                }
            }
            k--;
            if (k < 0)
                break;
        }
        return res;
    }

    private void dfsParentMap(TreeNode root, Map<TreeNode, TreeNode> parentMap) {
        // preeOrder
        if (root == null)
            return;
        if (root.left != null) {
            parentMap.put(root.left, root);
        }

        if (root.right != null) {
            parentMap.put(root.right, root);
        }
        dfsParentMap(root.left, parentMap);
        dfsParentMap(root.right, parentMap);
    }
}