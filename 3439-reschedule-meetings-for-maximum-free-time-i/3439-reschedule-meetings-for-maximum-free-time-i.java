class Solution {
    public int maxFreeTime(int eventTime, int k, int[] startTime, int[] endTime) {
        int n = startTime.length;
        int freeTime[] = new int[n + 1];
        int end = 0;
        for (int i = 0; i < n; i++) {
            freeTime[i] = startTime[i] - end;
            end = endTime[i];
        }
        freeTime[n] = eventTime - end;
        int maxGap = 0;
        int l = 0;
        int r = 0;
        int gapSum = 0;
        while (r < freeTime.length) {
            gapSum += freeTime[r];
            if (r - l + 1 == k + 1) {
                maxGap = Math.max(maxGap, gapSum);
                gapSum -= freeTime[l];
                l++;
            }
            r++;
        }
        return maxGap;
    }
}