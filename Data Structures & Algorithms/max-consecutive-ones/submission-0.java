class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int l = 0;
        int bestMax = 0;
        int currMax = 0;

        while(l < nums.length) {
            if (nums[l] == 1) {
                currMax += 1;
            }
            else {
                currMax = 0;
            }
            if (currMax > bestMax) {
                bestMax = currMax;
            }
            l++;
        }
        return bestMax;
    }
}