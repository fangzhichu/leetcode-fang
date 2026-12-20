class Solution {
    public int findShortestSubArray(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        Map<Integer, Integer> first = new HashMap<>();
        Map<Integer, Integer> last = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            count.put(x, count.getOrDefault(x, 0) + 1);
            if (!first.containsKey(x)) {
                 first.put(x, i);
            }
            last.put(x, i);
        }

        int maxFreq = 0;
        for (int v : count.values()) {
            maxFreq = Math.max(maxFreq, v);
        }

        int ans = nums.length;
        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            int num = entry.getKey();
            int freq = entry.getValue();
            if (freq == maxFreq) {
                int len = last.get(num) - first.get(num) + 1;
                ans = Math.min(ans, len);
            }
        }
        return ans;
    }
}