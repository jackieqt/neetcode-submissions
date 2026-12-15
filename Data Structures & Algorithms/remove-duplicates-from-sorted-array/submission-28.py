class Solution:
    def removeDuplicates(self, nums: List[int]) -> int:
        length = len(nums)

        l = 0
        r = 1

        while (r < length):
            if nums[l] != nums[r]:
                nums[l + 1] = nums [r]
                l += 1
            r += 1
        
        return l+ 1


        