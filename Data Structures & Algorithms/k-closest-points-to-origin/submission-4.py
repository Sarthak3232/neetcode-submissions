class Solution:
    def kClosest(self, points: List[List[int]], k: int) -> List[List[int]]:

        #either create hashmap distances : points, then hashmap & loop

        #create minHeap list then pop element when gone above k elems
        
        def originDistance ( x: int, y: int):
            return math.sqrt(x**2 + y**2)

        sortedArray = []
        for x,y in points:
            sortedArray.append([originDistance(x,y), [x, y]])
        
        sortedArray.sort(key=lambda x: x[0])
        output=[]
        for i in range(k):
            output.append( sortedArray[i][1])
        return output



        
        