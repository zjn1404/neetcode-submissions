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
    public int goodNodes(TreeNode root) {
        return countGoodNode(root, Integer.MIN_VALUE);
    }

    private int countGoodNode(TreeNode root, int max) {
        if (root == null) return 0;

        max = Math.max(root.val, max);
        int leftCnt = countGoodNode(root.left, max);
        int rightCnt = countGoodNode(root.right, max);
        int plus = max > root.val ? 0 : 1;
        
        return plus + leftCnt + rightCnt;
    }
}