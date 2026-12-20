class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        int repeat = 0, missing = 0;
        boolean[] vis = new boolean[n + 1];

        for (int x : nums) {
            if (vis[x]) {
                repeat = x;
            }
            vis[x] = true;
        }
        for (int i = 1; i <= n; i++) {
            if (!vis[i]) {
                missing = i;
                break;
            }
        }
        return new int[]{repeat, missing};
    }
}