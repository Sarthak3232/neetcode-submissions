class Solution {
    public int lengthOfLongestSubstring(String s) {
        //input : string s
        // output: longest substring w/o duplicates

        // zxyzxyz -> 3
        // zxyxz -> 3
        // xxxx -> 1

        //know which characters have already been seen in the current substring
        // know what index each character is at: so we know where to start the next substring from
        // sliding windows, - know first and last index to get length

        char[] chars = s.toCharArray();
        
        System.out.println(chars.length);
        //a: 0 b:2, left =2, right =3, cur=1, max =2
        Map<Character, Integer> pairs = new HashMap<>();
        //char: most recent index
        int left = 0; 
        int right = 0;
        int maxLength= 0;
        int currLength = 0;
        for(int i = 0; i < chars.length; i++){
            if(!pairs.containsKey(chars[i])){
                //continue substring
                //record char
                pairs.put(chars[i], i);
            }else{
                //if char is already in there, shift left pointer
                left = Math.max(left, pairs.get(chars[i]) +1) ;
                pairs.put(chars[i], i);
            }
            right += 1;
            currLength = right - left;
            if(currLength > maxLength){
                maxLength = currLength;
            }
        }
        return maxLength;
    }
}
