# Last updated: 12/28/2026, 11:56:49 AM
class Solution:
    def countRatioSubarrays(self, nums: list[int], a: int, b: int) -> int:
        valid_count=0
        n=len(nums)

        for i in range(n):
            even_count=0
            odd_count=0
            for j in range(i,n):
                if nums[j]%2==0:
                    even_count+=1
                else:
                    odd_count+=1

                if odd_count>0:
                    if even_count * b <= a* odd_count:
                        valid_count+=1

        return valid_count
        