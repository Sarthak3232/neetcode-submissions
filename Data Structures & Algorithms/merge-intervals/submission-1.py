class Solution:
    def merge(self, intervals: List[List[int]]) -> List[List[int]]:
        intervals = sorted(intervals)

        index = 0
        ans = []
        curStart = intervals[0][0]
        curEnd = intervals[0][1]
        while( index < len(intervals) ):
            
            if index == len(intervals) -1:
                #last element
                ans.append([curStart, max(curEnd, intervals[index][1])])
                break
            
            if curEnd < intervals[index +1][0]:
                #not overlapping
                ans.append([curStart, curEnd])
                curStart = intervals[index +1][0]
                curEnd = intervals[index +1][1]
            else:
                #curStart stays same
                curEnd = max(curEnd, intervals[index + 1][1])


            index+=1

        return ans


        
        


        