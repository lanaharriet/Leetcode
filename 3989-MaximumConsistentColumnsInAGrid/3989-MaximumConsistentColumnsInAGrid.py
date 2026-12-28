# Last updated: 12/28/2026, 11:56:54 AM
class Solution:
    def maxConsistentColumns(self, grid: List[List[int]], limit: int) -> int:
        m, n = len(grid), len(grid[0])

        dp = [1] * n
        for j in range(1, n):
            for j_prev in range(j):
                is_valid = True
                for i in range(m):
                    if abs(grid[i][j] - grid[i][j_prev]) > limit:
                        is_valid = False
                        break
                if is_valid: dp[j] = max(dp[j], dp[j_prev] + 1)
                    
        return max(dp)