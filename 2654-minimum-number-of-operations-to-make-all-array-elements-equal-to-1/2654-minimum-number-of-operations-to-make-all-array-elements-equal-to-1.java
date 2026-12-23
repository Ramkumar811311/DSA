class Solution {
    public static int GCD(int a, int b) {
        while (a % b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return b;
    }

    public int minOperations(int[] nums) {
        int count1 = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 1) {
                count1++;
            }
        }
        if (count1 > 0) {
            return n - count1;
        }

        int minOp = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length - 1; i++) {
            int gcd = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                gcd = GCD(gcd, nums[j]);
                if (gcd == 1) {
                    minOp = Math.min(minOp, j - i);
                    break;
                }
            }
        }
        if (minOp == Integer.MAX_VALUE) {
            return -1;
        }
        return minOp + n - 1;
    }
}