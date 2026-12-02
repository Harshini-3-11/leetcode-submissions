class Solution {
    public int dominantIndex(int[] nums) {
        int max = nums[0];
        int secondmax = 0;
        int index = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > max) {
                secondmax = max;
                max = nums[i];
                index = i;
            } else if (nums[i] > secondmax) {
                secondmax = nums[i];
            }
        }

        if (max >= 2 * secondmax) {
            return index;
        }

        return -1;
    }
}