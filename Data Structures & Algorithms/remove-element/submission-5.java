class Solution {
    public int removeElement(int[] nums, int val) {
        int k = nums.length;
        int i = 0;

        while (i < k) {
            if (nums[i] == val) {
                k--;
                nums[i] = nums[k];
            }
            else {
                i++;
            }
        }
        return k;
    }


}