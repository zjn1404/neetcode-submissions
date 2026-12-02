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
        if (root == null) return Collections.emptyList();

        Deque<TreeNode> levelQueue = new ArrayDeque<>();
        levelQueue.add(root);
        List<List<Integer>> list = new ArrayList<>();
        
        while (!levelQueue.isEmpty()) {
            int width = levelQueue.size();
            List<Integer> levelList = new ArrayList<>(); 
            for (int i = 0; i < width; i++) {
                TreeNode node = levelQueue.poll();
                levelList.add(node.val);
                if (node.left != null) levelQueue.add(node.left);
                if (node.right != null) levelQueue.add(node.right);
            }

            list.add(levelList);
        }

        return list;
    }

    private void levelOrder(TreeNode root, List<List<Integer>> list) {
        if (root == null) return;


    }
}