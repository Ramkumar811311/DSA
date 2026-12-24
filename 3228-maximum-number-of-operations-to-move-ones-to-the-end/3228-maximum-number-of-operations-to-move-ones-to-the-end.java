class Solution {
    public int maxOperations(String s) {
        int count1 = 0;
        int maxOp = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '1') {
                count1++;
            } else if (i > 0 && s.charAt(i - 1) == '1') {
                maxOp += count1;
            }
        }
        return maxOp;
    }
}