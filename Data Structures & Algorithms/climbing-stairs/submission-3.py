class Solution:
    def climbStairs(self, n: int) -> int:

        dp =[0,1,2]

        #base case: 
        # 1 stairs left -> 1 way
        # 2 stairs left -> 2 ways 2step. 1step+1step

        # 5-> 3 
        #3 -> calc 2 &1
        #4 -> calc 3 & 2-> calc 2& 1
        if (n == 0 or n== 1. or n==2):
            return dp[n]
        x = 3
        while (x <= n):
            dp.append(dp[x-1] + dp[x-2])
            x+=1
        return dp[x-1]

