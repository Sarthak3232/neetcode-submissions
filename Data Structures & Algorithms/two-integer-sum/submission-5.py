class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        #create hashmap that contains vals already looped through
        #hashmap: val: index

        hashmap = {}
        for i in range(len(nums)):
            if (target - nums[i]) in hashmap:
                otherIndex = hashmap[target - nums[i]]
                return [ otherIndex, i]
            else:
                hashmap[nums[i]] = i
        return [0,0]

        #check if target - cur val already exists
        