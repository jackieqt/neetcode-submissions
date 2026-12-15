class Solution:
    def removeElement(self, nums: List[int], val: int) -> int:

        length = len(nums)

        
        l = 0
        r = 0

        while (r < length):
            if (nums[r] != val):
                nums[l] = nums[r]
                l += 1
            r += 1
        
        return l