
class Solution {
    public int majorityElement(int[] nums) {

        int count = 0;
        int left = 0;
        int right = 0;

        while (left < nums.length) {

            if (count == 0) {
                right = nums[left];
            }

            if (nums[left] == right) {
                count++;
            } else {
                count--;
            }

            left++;
        }

        return right;
    }
}
