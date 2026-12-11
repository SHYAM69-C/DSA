
class Solution {
    public int countMaxOrSubsets(int[] nums) {
        int maxOr = 0;

        for (int num : nums) {
            maxOr |= num;
        }

        int[] count = new int[1];

        countSubsets(nums, 0, 0, maxOr, count);

        return count[0];
    }

    private void countSubsets(int[] nums, int index,
                              int currentOr, int maxOr, int[] count) {

        if (index == nums.length) {
            if (currentOr == maxOr) {
                count[0]++;
            }
            return;
        }

        // Include current element
        countSubsets(nums, index + 1,
                     currentOr | nums[index], maxOr, count);

        // Exclude current element
        countSubsets(nums, index + 1,
                     currentOr, maxOr, count);
    }
}
