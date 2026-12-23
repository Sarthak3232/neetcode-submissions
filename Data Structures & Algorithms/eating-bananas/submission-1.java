class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // h - #hours u have to eat alla these
        // piles[] = #bananas in each 
        // k - bananas per hour 
    //run binary search over smth. max shuold be the #bananas in biggest pile
        // we know its between 1 and pileWmaxBanana

        //run a  binary search on that value range and find the one that works
        int left = 1;
        int right =  piles[0];
        for(int i = 0; i < piles.length; i++){
            if (piles[i] > right){
                right = piles[i];
            }
        }
        //left = 1, right = 4

        //run a binary search on all values and go left if we know it works
        int ans = right;
        while(left <= right){
            int middle = (left + right)/2;
            if(works(middle, piles, h)){
                ans = middle;
                right = middle -1;
            }else{
                left = middle + 1;
            }
        }

        return ans;

    }

    public boolean works(int k, int[] piles, int h){
        //6 per hour, 
        long totalHoursTaken = 0;
        for(int i = 0 ; i < piles.length; i++){
            int bananas = piles[i];
            if(bananas % k == 0){
                totalHoursTaken += bananas/k;
            }else{
                totalHoursTaken += Math.floor(bananas / k) + 1;
            }
        }
        return totalHoursTaken <= h;
    }
}
