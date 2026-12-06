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
    int minDiff = Integer.MAX_VALUE;
    TreeNode pre;
    public int getMinimumDifference(TreeNode root) {
        inOrder(root);
        return minDiff;
    }

    void inOrder(TreeNode cur) {
        if (cur == null) return;
        inOrder(cur.left);
        if (pre != null) {
            minDiff = Math.min(minDiff, cur.val - pre.val);
        }
        pre = cur;
        inOrder(cur.right);
    }
}