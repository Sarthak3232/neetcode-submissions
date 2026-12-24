class NumArray:

    def __init__(self, nums: List[int]):
        
        self.nums = nums
        self.sums = []
        sum =0
        for i in self.nums:
            sum += i
            self.sums.append(sum)

    def sumRange(self, left: int, right: int) -> int:
        if left == 0:
            return self.sums[right]
        return self.sums[right] - self.sums[left-1]
        

        #optimized approach: if we already calc sums, we dont calc it again
        #[-2, 0, 3, -5, 2, -1]
        #range(0, 5) -> return sums[5-0] =
        #range(0,4) -> return sums[4-0]
        #range(0,1) -> return sums[1-0] = sums[1] 
        #range( 1,2) -> return sums[2-0] - sums[1-0] = -2 

        #[-2, -2, 1, -4, -2, -3]
        
