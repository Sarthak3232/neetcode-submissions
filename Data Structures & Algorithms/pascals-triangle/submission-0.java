class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        // list[r][c] = list[r-1][c-1] +list[r-1][c]
        for(int row = 0; row < numRows; row++){
            List<Integer> rowList = new ArrayList<>();
            
            for(int c = 0; c < row+1; c++){
                if(c==row || c==0){
                    rowList.add(1);
                }else{
                    rowList.add(ans.get(row-1).get(c) + ans.get(row-1).get(c-1));
                }
            }
            ans.add(rowList);
        }
        return ans;
    }


}