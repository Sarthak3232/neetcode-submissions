class Solution:
    def merge(self, intervals: List[List[int]]) -> List[List[int]]:
        intervals = sorted(intervals)

        ans = [ intervals[0] ]

        for start, end in intervals:
            #overlapping if ans[-1][1] (last of interval) >= start
            if ans[-1][1] >= start:
                #check which end is greater
                newMax = max(end, ans[-1][1] )
                ans[-1][1] = newMax
            else:
                #not overlapping    
                ans.append([start, end])

                

        return ans


        
        


        