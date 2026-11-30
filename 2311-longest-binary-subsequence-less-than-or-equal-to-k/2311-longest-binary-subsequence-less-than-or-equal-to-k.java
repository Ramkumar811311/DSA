class Solution {
    public int longestSubsequence(String s, int k) {
        int required = k;
        int len = 0;
        int n = 1;
        for (int i = s.length() - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            int bit = ch - '0';
            if (bit == 0) {
                len++;
            } else if (bit * n <= required) {
                len++;
                required -= bit * n;
            }
            if (n <= k) {
                n *= 2;
            }
        }
        return len;
    }
}