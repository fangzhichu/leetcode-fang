class Solution {
    public boolean buddyStrings(String s, String goal) {
        if (s.length() != goal.length()) return false;
        int first = -1, second = -1;
        int[] cnt = new int[26];
        boolean hasDuplicate = false;

        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            char b = goal.charAt(i);
            cnt[a - 'a']++;
            if (cnt[a - 'a'] >= 2) hasDuplicate = true;

            if (a != b) {
                if (first == -1) {
                    first = i;
                } else if (second == -1) {
                    second = i;
                } else {
                    return false;
                } 
            }
        }
        if (first != -1 && second != -1) {
            return s.charAt(first) == goal.charAt(second) && s.charAt(second) == goal.charAt(first);
        }
        if (first == -1) {
            return hasDuplicate;
        }
        return false;
    }
}