class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < list1.length; i++) {
            map.put(list1[i], i);
        }

        int minSum = Integer.MAX_VALUE;
        List<String> res = new ArrayList<>();

        for (int j = 0; j < list2.length; j++) {
            String s = list2[j];
            if (map.containsKey(s)) {
                int sum = map.get(s) + j;
                if (sum < minSum) {
                    minSum = sum;
                    res.clear();
                    res.add(s);
                } else if (sum == minSum) {
                    res.add(s);
                }
            }
        }
        return res.toArray(new String[0]);
    }
}