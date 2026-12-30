class Solution:
    def kClosest(self, points: List[List[int]], k: int) -> List[List[int]]:

        #either create hashmap distances : points, then hashmap & loop

        #create minHeap list then pop element when gone above k elems
        
        def originDistance ( x: int, y: int):
            return math.sqrt(x**2 + y**2)

        minHeap = []
        for x,y in points:
            distance = originDistance(x,y)
            minHeap.append([distance, [x, y]])
        
        heapq.heapify(minHeap)

        output = []
        i = 0
        while i< k:
            if len(minHeap) > 0:
                output.append(heapq.heappop(minHeap)[1])
                i+=1

            else:
                break

        return output;




        
        