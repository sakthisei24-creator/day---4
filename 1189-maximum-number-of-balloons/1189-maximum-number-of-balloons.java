class Solution {
    public int maxNumberOfBalloons(String text) {
        int[] freq = new int[26];

        // Count character frequencies
        for (int i = 0; i < text.length(); i++) {
            freq[text.charAt(i) - 'a']++;
        }

        // Find the minimum possible number of "balloon"
        int b = freq['b' - 'a'];
        int a = freq['a' - 'a'];
        int l = freq['l' - 'a'] / 2;
        int o = freq['o' - 'a'] / 2;
        int n = freq['n' - 'a'];

        return Math.min(b, Math.min(a,
               Math.min(l, Math.min(o, n))));
    }
}