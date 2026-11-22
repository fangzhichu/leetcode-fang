import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums1) {
            cnt.put(x, cnt.getOrDefault(x, 0) +  1);
        }
        List<Integer> res = new ArrayList<>();
        for (int x : nums2) {
            if (cnt.containsKey(x) && cnt.get(x) > 0) {
            res.add(x);
            cnt.put(x, cnt.get(x) - 1);
        }
    }
    int[] ans = new int[res.size()];
    for (int i = 0; i < ans.length; i++) {
        ans[i] = res.get(i);
    }
    return ans;
    }
}
   