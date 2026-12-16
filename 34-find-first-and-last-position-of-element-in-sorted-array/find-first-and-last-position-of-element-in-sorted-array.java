class Solution {

    public static int firstOccur(int nums[], int k) {
        int low = 0;
        int high = nums.length - 1;
        int first = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == k) {
                first = mid;
                high = mid - 1;
            } else if (nums[mid] < k) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }

        }
        return first;
    }

    public static int lastOccur(int nums[], int k) {
        int low = 0;
        int high = nums.length - 1;
        int last = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == k) {
                last = mid;
                low = mid + 1;
            } else if (nums[mid] < k) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }

        }
        return last;
    }

    public int[] searchRange(int[] nums, int target) {
        int first = firstOccur(nums, target);
        if (first == -1) {
            return new int[] { -1, -1 };
        }
        int last = lastOccur(nums, target);
        return new int[] { first, last };

    }
}
