class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        #prices: list of prices on a day
        #output: max profit possible

        #brute force:  loop thru and find biggest neg difference

        #keep track of lowest price and highest profit
        #left & right pointer
        # if right - left > 0 , check against max & update right
        # if cur < left : upate left & right
        maxNum = 0
        l,r = 0,1
        while r < len(prices):
            if prices[r] - prices[l] > 0:
                maxNum = max(maxNum, prices[r] - prices[l])
            if prices[r] < prices[l]:
                l = r
            r +=1
        return maxNum

