class Solution {
    public int maxDiff(int num) {
        String a = String.valueOf(num);
        for (int i = 0; i < a.length(); i++) {
            char ch = a.charAt(i);
            if (ch != '9') {
                a=a.replace(ch, '9');
                break;
            }
        }
        String b = String.valueOf(num);
        for (int i = 0; i < b.length(); i++) {
            char ch = b.charAt(i);
            if (i == 0 && ch != '1') {
                b=b.replace(ch, '1');
                break;
            } else if (ch != '0' && ch != b.charAt(0)) {
                b=b.replace(ch, '0');
                break;
            }
        }

        int maxDiff = Integer.parseInt(a) - Integer.parseInt(b);
        return maxDiff;
    }
}