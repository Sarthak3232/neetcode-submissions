class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int left = 0;
        int right = 0;
        for(int i : weights){
            right += i;
            if (i > left){
                left = i;  
            }
        }
        while(left < right){
            int middle = (left + right)/2;
            if(works(weights, days, middle)){
                right = middle;
            }else{
                left = middle + 1;
            }
        }
        return left;
    }
    public boolean works(int[] weights, int days, int capacity){
        int daysTaken = 1;
        int curr = 0;
        for(int i: weights){
            if(curr + i > capacity){
                curr = 0;
                daysTaken++;
            }
            curr += i;
        }
        if(daysTaken> days){
            return false;
        }
        return true;
    }
}