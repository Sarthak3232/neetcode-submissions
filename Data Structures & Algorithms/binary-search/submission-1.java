class Solution {
    public int search(int[] nums, int target) {
        //find target
        //given ascedning nums

        //naive solution
        // loop thru one at a time - n time

        //binary search
        // loook at middle, if target < root, look on left side
        //if target > root, look on right side

        int left = 0;
        int right = nums.length - 1;
        while( left <= right){
            int middle = (left + right)/2;
            if(target == nums[middle]){
                return middle;
            }else if( target < nums[middle]){
                right = middle - 1;
            }else if ( target > nums[middle]){
                left = middle +1 ;
            }
        }
        return -1;
    }
}