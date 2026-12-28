# Last updated: 12/28/2026, 11:56:16 AM
class Solution(object):
    def canReach(self, start, target):
        return(start[0] + start[1]) % 2==(target[0]+target[1])%2
        