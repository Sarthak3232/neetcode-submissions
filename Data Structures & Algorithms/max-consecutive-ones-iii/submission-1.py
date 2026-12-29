class Solution:
    def longestOnes(self, nums: List[int], k: int) -> int:
        #nums: integer list
        #k: max # of 0's we can flip to 1

        # 11100011110
        #1010
        
        #keep track : #of 0s flipped already, length, maxLength
        l,r = 0,0
        numZeros = 0
        maxLength = 0

        while r < len(nums) :
    
            if nums[r] ==0:
                numZeros +=1
            
            while numZeros > k:
                if nums[l] ==0:
                    numZeros-=1
                l+=1
            length = r-l +1
            if length > maxLength:
                maxLength = length

            r+=1 
        return maxLength
        



        


            

        