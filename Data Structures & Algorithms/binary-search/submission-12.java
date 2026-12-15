class Solution {
    public int search(int[] nums, int target) {
        if (nums.length == 0) {
            return -1;
        }
        int middle = nums.length / 2;
        int left = 0;
        int right = nums.length -1;
        if (nums[middle] == target) return middle;
        if (nums[left] == target) return left;
        if (nums[right] == target) return right;
        while(right - left > 1) {
            if (nums[middle] == target) {
                return middle;
            }
            if (nums[middle] > target) {
                right = middle;
            } else {
                left = middle;
            }
            middle = (left + right) / 2;
        }
        return -1;
    }
}
