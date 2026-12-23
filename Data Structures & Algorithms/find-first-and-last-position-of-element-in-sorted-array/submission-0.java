class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = findEdge(nums,target, true );
        int last = findEdge(nums,target, false );
        int[] ans = {first, last};
        return ans;
    }

    public int findEdge(int[] nums, int target, boolean first){
        int left = 0;
        int right = nums.length - 1;
        int ans = -1;
        while(left <= right){
            int middle = (left + right)/2;
            if(target < nums[middle]){
                right = middle -1;
            }
            if(target > nums[middle]){
                left = middle + 1;
            }
            if(target == nums[middle]){
                ans = middle;
                if(first){
                    right = middle -1;
                }else{
                    left = middle + 1;
                }
            }
        }
        return ans;
    }
}