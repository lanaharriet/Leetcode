# Last updated: 12/28/2026, 11:56:41 AM
from bisect import bisect_left, insort
class Solution:
    def countRatioSubarrays(self, nums: list[int], a: int, b: int) -> int:
        n=len(nums)
        ans=0
        last_odd=-1

        S=[0]*(n+1)
        even,odd=0,0
        for i in range(n):
            if nums[i] % 2==0:
                even+=1
            else:
                odd+=1
            S[i+1]=even * b - odd*a

        active_prefixes=[]
        last_added=-1

        for j in range(n):
            if nums[j] %2!=0:
                last_odd=j

            if last_odd!=-1:
                while last_added <last_odd:
                    insort(active_prefixes, S[last_added +1])
                    last_added+=1

                target=S[j+1]
                idx=bisect_left(active_prefixes,target)
                ans+=len(active_prefixes)-idx

        return ans
        