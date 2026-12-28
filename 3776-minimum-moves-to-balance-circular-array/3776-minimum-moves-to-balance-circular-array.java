class Solution {
    public long minMoves(int[] balance) {
        int n = balance.length;
        long sum = 0;
        int culPritInd = 0;
        for (int i = 0; i < n; i++) {
            if (balance[i] < 0) {
                culPritInd = i;
            }
            sum += balance[i];
        }
        if (sum < 0) {
            return -1;
        }
        int dist = 1;
        long minMov = 0;
        while (balance[culPritInd] < 0) {
            int left = (culPritInd - dist + n) % n;
            int right = (culPritInd + dist) % n;

            long total = balance[left] + balance[right];
            if (left == right) {
                total -= balance[left];
            }
            long temp = Math.min(-balance[culPritInd], total);
            balance[culPritInd] += temp;
            minMov+=dist*temp;
            dist++;
        }
        return minMov;
    }
}