class Solution {
     static class Node {
        Node[] children;
        boolean eow;
        int childcount = 0;

        public Node() {
            children = new Node[26];
            for (int i = 0; i < 26; i++) {
                children[i] = null;
            }
        }
    }

    static Node root = new Node();

    public static void insert(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            int ind = word.charAt(i) - 'a';
            if (node.children[ind] == null) {
                node.children[ind] = new Node();
                node.childcount++;
            }
            node = node.children[ind];
        }
        node.eow = true;
    }

    public static String findLongestCommonPrefix() {
        Node node = root;
        StringBuilder sb = new StringBuilder();
        while (node.childcount == 1 && !node.eow) {
            for (int i = 0; i < 26; i++) {
                if (node.children[i] != null) {
                    char ch = (char) (i + 'a');
                    sb.append(ch);
                    node = node.children[i];
                    break;
                }
            }
        }
        return sb.toString();
    }
    public String longestCommonPrefix(String[] strs) {
        root = new Node();
        for (int i = 0; i < strs.length; i++) {
            insert(strs[i]);
        }
        return findLongestCommonPrefix();
    }
}