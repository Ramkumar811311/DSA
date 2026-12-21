class Solution {
    public long minCost(int[] basket1, int[] basket2) {
        int min = Integer.MAX_VALUE;

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int fruit : basket1) {
            min = Math.min(fruit, min);
            map.put(fruit, map.getOrDefault(fruit, 0) + 1);
        }
        for (int fruit : basket2) {
            min = Math.min(fruit, min);
            map.put(fruit, map.getOrDefault(fruit, 0) - 1);
        }

        List<Integer> finalList = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int key = entry.getKey();
            int value = entry.getValue();

            if (value % 2 != 0) {
                return -1;
            }
            for (int i = 1; i <= Math.abs(value) / 2; i++) {
                finalList.add(key);
            }
        }
        Collections.sort(finalList);
        long minCost = 0;
        for (int i = 0; i < finalList.size() / 2; i++) {
            minCost += Math.min(finalList.get(i), min * 2);
        }
        return minCost;
    }
}