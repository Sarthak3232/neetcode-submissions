class Solution {
    public int lastStoneWeight(int[] stones) {
        // 2,3,6,2,4 
        // 6,4,3,2,2

        //x = 6, y = 4, y=null, and x=2

        //ending situations are : stones.length <=1 
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        for(int i : stones){
            maxHeap.offer(i);
        }

        while(maxHeap.size() > 1){
            int x = maxHeap.poll(); //takes one out
            int y = maxHeap.peek(); //keeps value in there

            if(x==y){
                maxHeap.poll();//get rid of y
            }else{
                y = Math.abs(x-y);
                maxHeap.poll();
                maxHeap.offer(y); //adds the difference back in 
            }
        }
        if(maxHeap.size() > 0){
            return maxHeap.peek();
        }else{return 0;}
        //add all weights to priorityq eue 
        // while length>1  -> crash 2 biggest together -> update value in prioritque
        //return 0 if none left or the weight of the last one
    }
}
