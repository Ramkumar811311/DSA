class Solution {
    public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
        HashSet<Integer> sadUserSet = new HashSet<>();
        for (int friends[] : friendships) {
            int u = friends[0] - 1;
            int v = friends[1] - 1;

            HashSet<Integer> langset = new HashSet<>();
            for (int element : languages[u]) {
                langset.add(element);
            }

            boolean isSad = true;
            for (int element : languages[v]) {
                if (langset.contains(element)) {
                    isSad = false;
                    break;
                }
            }
            if (isSad == true) {
                sadUserSet.add(u);
                sadUserSet.add(v);
            }
        }

        int mostKnownLang = 0;
        int language[] = new int[n + 1];
        for (int user : sadUserSet) {
            for (int lang : languages[user]) {
                language[lang]++;
                mostKnownLang = Math.max(mostKnownLang, language[lang]);
            }
        }

        return sadUserSet.size() - mostKnownLang;
    }
}