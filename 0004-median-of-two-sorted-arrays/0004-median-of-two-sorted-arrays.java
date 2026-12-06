
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int left = 0;
        int right = m;

        while (left <= right) {

            int i = (left + right) / 2;
            int j = (m + n + 1) / 2 - i;

            boolean left1 = (i == 0 || j == n ||
                    nums1[i - 1] <= nums2[j]);

            boolean left2 = (j == 0 || i == m ||
                    nums2[j - 1] <= nums1[i]);

            if (left1 && left2) {

                int maxLeft;

                if (i == 0)
                    maxLeft = nums2[j - 1];
                else if (j == 0)
                    maxLeft = nums1[i - 1];
                else if (nums1[i - 1] > nums2[j - 1])
                    maxLeft = nums1[i - 1];
                else
                    maxLeft = nums2[j - 1];

                if ((m + n) % 2 == 0) {

                    int minRight;

                    if (i == m)
                        minRight = nums2[j];
                    else if (j == n)
                        minRight = nums1[i];
                    else if (nums1[i] < nums2[j])
                        minRight = nums1[i];
                    else
                        minRight = nums2[j];

                    return ((double)maxLeft + minRight) / 2;
                }

                return maxLeft;
            }

            else if (i > 0 && j < n && nums1[i - 1] > nums2[j]) {
                right = i - 1;
            }
            else {
                left = i + 1;
            }
        }

        return 0.0;
    }
}
