class Solution:
    def numIslands(self, grid: List[List[str]]) -> int:
        #dfs through when a single 1 is found. then mark it as 0
        def dfs(x:int, y:int, grid: List[List[str]]):
            grid[x][y] = "0"
            
            #check if up valid & ==1
            if x-1 >= 0 and grid[x-1][y] == "1":
                dfs(x-1, y, grid)
            #check if down valid & ==1
            if x+1 < len(grid) and grid[x+1][y] == "1":
                dfs(x+1, y, grid)
            #check if right valid & ==1
            if y+1 < len(grid[0]) and grid[x][y+1] == "1":
                dfs(x, y+1, grid)
            #check if left valid & ==1
            if y-1 >= 0 and grid[x][y-1] == "1":
                dfs(x, y-1, grid)
        numIslands = 0
        for x in range(len(grid)):
            for y in range(len(grid[0])):
                curr = grid[x][y]
                if curr == "1":
                    dfs(x, y, grid)
                    numIslands+=1

        return numIslands
        

        
