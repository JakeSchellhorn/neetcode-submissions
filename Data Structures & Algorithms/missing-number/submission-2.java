class Solution {
    public int missingNumber(int[] nums) {
        int range = nums.length;
        Arrays.sort(nums);
        for (int i = 0; i < range; i++) {
            if (nums[i] == i) {
                continue;
            } else {
                return i;
            }
        }
        return range;
    }
}
