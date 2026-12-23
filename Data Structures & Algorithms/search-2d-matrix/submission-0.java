class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        

        // ordered in nondecreasing order
        //return if target exists 
        int rows = matrix.length;
        int columns = matrix[0].length;

        //step 1: run binary search on rows to find the row    val[0] =< target =<  val[1]

        int left = 0;
        int right = matrix.length -1;

        while(left<= right){
            //index of row to check
            int middle = (left + right )/2;

            int firstVal = matrix[middle][0];
            int lastVal = matrix[middle][columns -1];

            if( firstVal <=target && target <=  lastVal){
                //must be in this row IF this row contains val
                //run vinary search in that row
                int insideFirst = 0;
                int insideLast = columns -1;
                while(insideFirst <= insideLast){
                    int insideMiddle = (insideFirst + insideLast) / 2;
                    if(target == matrix[middle][insideMiddle]){
                        return true;
                    }else if(target < matrix[middle][insideMiddle]){
                        insideLast = insideMiddle - 1;
                    }else if (target > matrix[middle][insideMiddle]){
                        insideFirst = insideMiddle + 1;
                    }
                }
                //it must be in this row but isnt
                return false;

            } else if(target > lastVal){
                left = middle + 1;
            }else if(target < firstVal){
                right = middle - 1;
            }

        }
        return false;

        //step 2: run binary search on target row to check if target exists   
        
        // run binary search on the startin indexes  
    }
}
