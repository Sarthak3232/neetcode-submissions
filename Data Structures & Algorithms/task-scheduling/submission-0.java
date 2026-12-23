class Solution {
    public int leastInterval(char[] tasks, int n) {
        //inputs:
        // tasks: uppercase chars
        //n: # of cycles between identical tasks

        // store # of chars 
        // XXXYYABCDEFG;  
        // n = 3
        // XYABXYCDXYEFG
        //ans will be max(all tasks, interval created by largest val)
        HashMap<Character,Integer> charMap = new HashMap<>();
        for(char c: tasks){
            charMap.put(c, charMap.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Integer> counts = new PriorityQueue<>(Comparator.reverseOrder());
        int totalChars = 0;
        for(Map.Entry<Character, Integer> a: charMap.entrySet()){
            counts.offer(a.getValue());
            totalChars ++;
        }
        //assuming one character has max length
        
        int max = counts.poll();
        int blanks = (max -1) * n;
        int length = max + blanks;

        while(!counts.isEmpty() && counts.peek() == max){
            length ++;
            blanks -= counts.peek() -1;
            counts.poll(); 
        }

        //we know how many empty spots we have -> calc how many we can fit in
        while(!counts.isEmpty() ){
            blanks -= counts.poll();
        }
        if(blanks >=0){return length;}else{return tasks.length;}


        //XXYA n=2
        // XYAX
        //blanks = 2
        // length = 2+2= 4

        //XXYYA n=2
        // XYAX
        //blanks = 2
        // length = 2+2= 4

        // 
        // XIIIIIX


        //output: int 
        // min # of cycles needed
    }
}
