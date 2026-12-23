class KthLargest {
    PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
    int k = 0;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        for(int i : nums){
            maxHeap.offer(i);
        }
    }
    
    public int add(int val) {
        //[6,4,3,2]
        maxHeap.offer(val);
        int[] toadd = new int[k-1];
        for(int i = 0; i < k-1;i++){
            toadd[i] = maxHeap.poll();
        }
        int ans = maxHeap.peek();
        for(int a: toadd){
            maxHeap.offer(a);
        }
        return ans;

    }
}
