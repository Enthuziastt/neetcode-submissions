
class Solution {
    public boolean isAnagram(String s, String t) {
        // i will first insert all the values in hashmap
        // in the second iteration, i will remove occurance,
        // in the end, occurance of all of keys should be zero

        Map<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
//            this method getOrDefault is used for getting the occurance count of the
//            of the key from the map otherwise returns default value that we provide
        }
        for (char c : t.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) - 1);
        }

//        we now need to check if the values in the map are zero or not
        for (int value : map.values()) {
            if (value != 0) {
                return false;
            }
        }
        return true;
    }
}
