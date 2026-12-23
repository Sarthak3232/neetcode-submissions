class TimeMap:

    def __init__(self):
        self.hashmap = {}
        #{alice: [[1, happy], [3, nothappy]]}

        # alice : {timestamp: value}, alice={1:happy, 2:sad}
        #self.times = []
        #hashmap {alice: [1,3]}
    def set(self, key: str, value: str, timestamp: int) -> None:
        self.hashmap.setdefault(key, []).append ([timestamp, value])

        
    def get(self, key: str, timestamp: int) -> str:
        if key in self.hashmap:
            timestampValues = self.hashmap.get(key, [])
            bestTimestamp = -1
            left, right = 0, len(timestampValues) - 1
            while(left <=right):
                middle = (left + right )//2
                if timestampValues[middle][0] == timestamp:
                #best case
                    return timestampValues[middle][1]
                if timestampValues[middle][0] < timestamp:
                    left = middle + 1
                    bestTimestamp = middle
                else:
                    right = middle -1
            if bestTimestamp == -1:
                return ""
                #found no timestamps that are <=. {alice:6:happy} find: 2
            
            return timestampValues[bestTimestamp][1]
        return ""

        #run binary search on times 2d array with [timestamp, key] 
        # if timestamp doesnt exist get lower one

        #get self.hashamp[key][validTimeStamp] if exists

        
