class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        //        BST achieves O(log n) when balanced; a self-balancing Red-Black Tree
//        maintains this guarantee by rebalancing automatically.

        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        map = new TreeMap<>(map);
//        treemap naturally keeps the data in ascending order

        ArrayList<Map.Entry<Integer, Integer>> comparableList = new ArrayList<>(map.entrySet());
        comparableList.sort((a, b) -> b.getValue() - a.getValue());

        int i = 0;
        int[] comparedSet = new int[k];
        for (Map.Entry<Integer, Integer> pair : comparableList) {
            if (i >= k) {
                break;
            } else {
                comparedSet[i] = pair.getKey();
                i++;
            }
//            we only need top k elements
        }

        return comparedSet;
        
    }
}
