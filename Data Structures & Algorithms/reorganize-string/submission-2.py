class Solution:
    def reorganizeString(self, s: str) -> str:
        #method: always insert the most common character at the time UNLESS used before
        # decrease count after each one 

        #create hashmap of couunts
        #insert into max heap. [-count, character]
        #keep popping (most or 2nd most (if was prev element)) until all 0 counts

        counts = {}
        for character in s:
            counts[character] = counts.get(character, 0)  +1 
        maxHeap = []
        for character, count in counts.items():
            maxHeap.append([-count, character])
        
        heapq.heapify(maxHeap)
        #max heap created with character counts

        output = []
        prevChar = ''
        while len(maxHeap) != 0:
            nextChar = (heapq.heappop(maxHeap))
            #nextChar: count, char
            if nextChar[1] == prevChar:
                if len(maxHeap) ==  0: return ""
                secondMost = heapq.heappop(maxHeap)
                #insert firstMost again
                heapq.heappush(maxHeap, nextChar)
                nextChar = secondMost

            #next character obtained
            prevChar = nextChar[1]
            output.append(nextChar[1])
            nextChar[0] = nextChar[0] + 1

            if nextChar[0] != 0 :
                #more counts remaining. +1 bc python negative
                heapq.heappush(maxHeap, nextChar)
        output = "".join(output)
        return output
            
        
