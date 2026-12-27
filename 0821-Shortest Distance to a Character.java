class Solution {
    public int[] shortestToChar(String s, char c) {
        int n = s.length();
        int[] ans = new int[n];
        int pre = -n;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == c) {
                pre = i;
            }
            ans[i] = i - pre;
        }
        pre = 2 * n;
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == c) {
                pre = i;
            }
            ans[i] = Math.min(ans[i], pre - i);
        }
        return ans;
    }
}