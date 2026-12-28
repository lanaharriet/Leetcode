# Last updated: 12/28/2026, 11:56:57 AM
from bisect import bisect_right
from typing import List

class Solution:
    def countTasks(self, tasks: List[int], shifts: List[int]) -> List[int]:
        n=len(tasks)
        pref=[0]*(n+1)
        for i in range(n):
            pref[i+1] = pref[i] + tasks[i]

        ans=[]
        current_time_offset=0

        for shift in shifts:
            current_time_offset+=shift
            idx=bisect_right(pref,current_time_offset)-1

            if idx>=n:
                ans.append(0)
                current_time_offset=0
            else:
                ans.append(n-idx)

        return ans