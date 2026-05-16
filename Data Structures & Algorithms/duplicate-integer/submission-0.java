class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int flag = 0;
        for (int i : nums) {
            if (set.size() == 0) {
                set.add(i);
            } else {
                if (set.contains(i)) {
                    flag = 1;
                    break;
                } else {
                    set.add(i);
                }
            }
        }
        if (flag == 1) {
            return true;
        } else {
            return false;
        }
    }
}