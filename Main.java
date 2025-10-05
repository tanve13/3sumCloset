import java.util.Arrays;

class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums); // step 1
        int n = nums.length;
        int closest = nums[0] + nums[1] + nums[2]; // initial sum

        for (int i = 0; i < n - 2; i++) {
            int left = i + 1, right = n - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                // check if this sum is closer
                if (Math.abs(sum - target) < Math.abs(closest - target)) {
                    closest = sum;
                }

                if (sum == target) {
                    return sum; // perfect match
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return closest;
    }
}
public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] nums1 = {-1, 2, 1, -4};
        System.out.println(sol.threeSumClosest(nums1, 1)); // Output: 2

        int[] nums2 = {0, 0, 0};
        System.out.println(sol.threeSumClosest(nums2, 1)); // Output: 0
    }
}
