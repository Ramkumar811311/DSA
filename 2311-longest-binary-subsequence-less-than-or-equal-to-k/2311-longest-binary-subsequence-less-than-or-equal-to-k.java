class Solution {
    public int longestSubsequence(String s, int k) {
        int required = k;
        int len = 0;
        long power = 1;
        for (int i = s.length() - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            int bit = ch - '0';
            if (bit == 0) {
                len++;
            } else if (bit * power <= required) {
                len++;
                required -= bit * power;
            }
            if (power <= k) {
                power *= 2;
            }
        }
        return len;
    }
}