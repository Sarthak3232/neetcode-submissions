class KthLargest {
    PriorityQueue<Integer> maxHeap = new PriorityQueue<>();
    int k = 0;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        for(int i : nums){
            add(i);
        }
    }
    
    public int add(int val) {
        //[2,3,4]
        //[6,5,4,3,2]
        maxHeap.offer(val);
        if(maxHeap.size() > k){
            maxHeap.poll();
        }
        return maxHeap.peek();

    }
}
