class Solution {
    public int findMin(int[] nums) {

        //find the number where right < left
        //then 
        if(nums == null || nums.length ==0){
            return -1;
        }
        if(nums[0] <= nums[nums.length -1]){
            return nums[0];
        }
        int left = 0;
        int right = nums.length -1;

        while(left <= right){

            int middle = (left + right)/2;
            
            if(middle == 0){
                return nums[left] < nums[right] ? nums[left] : nums[right];
            }
            
            //if htis part is fully sorted already
            if(nums[left] < nums[right]){
                return nums[left];
            }
            
            
            if(nums[middle] < nums[middle-1]  ){
                //order is messed up
                return nums[middle];
            }

            //if left < middle -> we know everything in first half is good
            else if(nums[left] <= nums[middle]){
                //left side  is good 
                left = middle + 1;
            }
            else if (nums[right] > nums[middle]){
                //right side is good, so look on the left
                right = middle -1;
            }
        }   
        return -1;
    }
}
