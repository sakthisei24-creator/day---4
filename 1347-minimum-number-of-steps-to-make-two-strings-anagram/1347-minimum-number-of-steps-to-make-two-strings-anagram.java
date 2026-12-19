class Solution {
    public int minSteps(String s, String t) {
        int[] freq = new int[26];

        // Count characters in s
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Subtract characters in t
        for (int i = 0; i < t.length(); i++) {
            freq[t.charAt(i) - 'a']--;
        }

        // Count extra characters in t
        int count = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] < 0) {
                count += -freq[i];
            }
        }

        return count;
    }
}