class Solution {
    public int firstUniqChar(String s) {
        int[] count = new int[26];
        //统计字母出现的次数
        for (char c : s.toCharArray()) {
            count[c - 'a'] ++;
        }
        //再次遍历，找到第一个字符为一的下标
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (count[c - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }
}