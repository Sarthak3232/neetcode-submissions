class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> chars = new HashMap<>();
        //includes number of each individual chars in the string 
        for(char a: s.toCharArray()){
            chars.put(a, chars.getOrDefault(a, 0) +1);
        }

        for(char c: t.toCharArray()){
            if(!chars.containsKey(c)){
                return false;
            }else{
                int newVal = chars.get(c) -1;
                if(newVal == 0){
                    chars.remove(c);
                }else{
                    chars.put(c, newVal);
                }
            } 
        }
        if(chars.size() != 0){
            return false;
        }
        return true;
    }
}
