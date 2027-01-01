class Solution {

    public int findKthLargest(int[] nums, int k) {
        return quickSelect(nums, 0, nums.length - 1, nums.length - k);
    }

    public int quickSelect(int[] nums, int low, int high, int target) {

        int pivot = nums[high];
        int i = low;

        for (int j = low; j < high; j++) {
            if (nums[j] < pivot) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
            }
        }

        int temp = nums[i];
        nums[i] = nums[high];
        nums[high] = temp;

        if (i == target) {
            return nums[i];
        }

        if (i < target) {
            return quickSelect(nums, i + 1, high, target);
        }

        return quickSelect(nums, low, i - 1, target);
    }
}