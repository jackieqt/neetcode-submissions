class Solution {
    public int removeElement(int[] nums, int val) {
        return twoPointerTwo(nums, val);
    }

    public int twoPointerTwo(int[] nums, int val) {
        int l = 0;
        int r = nums.length;

        while (l < r) {
            if (nums[l] == val) {
                r--;
                nums[l] = nums[r];
            }
            else {
                l++;
            }
        }
        return r;
    }

    // Space: O(1) (no new structure)
    // Complexity: O(N) where N is length of nums
    public int twoPointerOne(int[] nums, int val) {
        int k = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }

    // Space: O(N) where N is length of nums
    // Time: O(N) + O(N) -> O(N) where N is length of nums
    public int bruteOne(int[] nums, int val) {
        int[] remaining = new int[nums.length];

        int x = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                remaining[x] = nums[i];
                x++;
            }
        }

        for (int j = 0; j < nums.length; j++) {
            if (j < x) {
                nums[j] = remaining[j];
            }
            else {
                nums[j] = 0;
            }
        }
        return x;
    }
}