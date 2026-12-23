class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        #input: 
        # k - the number of highest count elements we return
        # nums - list of all elems

        # {1: 1, 2:2, 3:3, 4:5, 5:2}
        # k=2 [3, 4]

        #create hashmap that maps numbers to count
        hashmap = {}
        for n in  nums:
            if n in hashmap:
                hashmap[n] = hashmap[n] + 1
            else:
                hashmap[n] = 1
        
        pairs = []
        for key,val in hashmap.items():
            pairs.append([val, key])

        #loop thru hashmap: if num count > current highest, replace it w/lowest
        pairs.sort(reverse=True)
        #[[3,3], [2,2], [1;1]]
        output = []
        for i in range(k):
            if( i < len(pairs)):
                output.append(pairs[i][1])

            
        return output

            

