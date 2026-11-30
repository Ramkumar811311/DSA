class Solution {
    public int maxDistance(String s, int k) {
        int maxDist = 0;

        int x = 0;
        int y = 0;
        int step = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == 'N') {
                y++;
            } else if (ch == 'S') {
                y--;
            } else if (ch == 'W') {
                x++;
            } else {
                x--;
            }
            step++;
            int dist = Math.abs(x) + Math.abs(y);
            int waste = step - dist;
            int extra = 0;
            if (waste != 0) {
                extra = Math.min(2 * k, waste);
            }
            maxDist = Math.max(maxDist, dist + extra);
        }
        return maxDist;
    }
}