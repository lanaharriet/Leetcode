# Last updated: 12/28/2026, 11:56:21 AM
class Solution(object):
    def maxPairStrength(self, nums):
        def get_gcd(a,b):
            while b:
                a,b=b,a%b
            return a

        max_strength=0
        n=len(nums)
        for i in range(n):
            for j in range(i+1,n):
                g=get_gcd(nums[i],nums[j])
                strength=(nums[i] * nums[j]) // (g*g)
                if strength > max_strength:
                    max_strength = strength
        return max_strength