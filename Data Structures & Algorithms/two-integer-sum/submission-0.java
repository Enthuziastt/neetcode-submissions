class Solution {
    public int[] twoSum(int[] nums, int target) {

        int[] result = new int[2];
        for (int i = 0; i < nums.length - 1; i++) {
            Long elem_1 = (long) nums[i];
//            we are performing typecasting here because this array was initially declared as type int, we
//            need to explicitly typecast that to long

            for (int j = i + 1; j < nums.length && j != i; j++) {
                Long elem_2 = (long) nums[j];
                if ((long) target == elem_2 + elem_1) {
                    result[0] = i;
                    result[1] = j;
                }
            }
        }
        return result;
    }
}
