class Solution:
    def removeDuplicates(self, nums: List[int]) -> int:
        length = len(nums)

        l = 1
        r = 1

        while (r < length):
            if nums[l-1] != nums[r]:
                nums[l] = nums [r]
                l += 1
            r += 1
        
        return l


        