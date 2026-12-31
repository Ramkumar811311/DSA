class Solution {
    public int minPartitions(String n) {
        int minOp = Integer.MIN_VALUE;
        for (int i = 0; i < n.length(); i++) {
            char ch = n.charAt(i);
            minOp = Math.max(minOp, ch - '0');
        }
        return minOp;
    }
}