class Solution:
    def maxProductDifference(self, nums: List[int]) -> int:
        # Step 1: Sort the array in ascending order
        nums.sort()

        # Step 2: Calculate the maximum product difference and return the result
        # The product of the last two elements (largest) minus the product of the first two elements (smallest)
        return (nums[-1] * nums[-2]) - (nums[0] * nums[1])