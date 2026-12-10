class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        for (int i = 0; i < k; i++) {
            int minIndex = 0;
            for (int j = 1; j < nums.length; j++) {
                if (nums[j] < nums[minIndex]) {
                    minIndex = j;
                }
            }
            if (nums[minIndex] == 0) {
                break;
            }
            if (nums[minIndex] > 0) {
                if ((k - i) % 2 != 0) {
                    nums[minIndex] = -nums[minIndex];
                }
                break;
            }
            nums[minIndex] = -nums[minIndex];
        }
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        return sum;
    }
}