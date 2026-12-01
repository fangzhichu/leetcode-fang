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
    List<Integer> resList = new ArrayList<>();
    int maxCount = 0;
    int count = 0;
    TreeNode pre = null;

    public int[] findMode(TreeNode root) {
        inOrder(root);
        int[] ans = new int[resList.size()];
        for (int i = 0; i < ans.length; i++) {
            ans[i] = resList.get(i);
        }
        return ans;
    }
    void inOrder(TreeNode cur) {
        if (cur == null) return;
        inOrder(cur.left);

        if (pre == null) {
            count = 1;
        } else if (pre.val == cur.val) {
            count ++;
        } else {
            count = 1;
        }
        pre = cur;

        if (count > maxCount) {
            maxCount = count;
            resList.clear();
            resList.add(cur.val);
        } else if (count == maxCount) {
            resList.add(cur.val);
        }

        inOrder(cur.right);
    }
}