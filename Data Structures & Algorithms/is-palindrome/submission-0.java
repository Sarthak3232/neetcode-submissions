class Solution {
    public boolean isPalindrome(String s) {
        ArrayList<Character> arr = new ArrayList<>();
        for(int i = 0; i < s.length(); i++){
            if(isValid(s.charAt(i))){
                arr.add(Character.toLowerCase(s.charAt(i)));
            }
        }

        int left = 0;
        int right = arr.size() - 1;
        while(left <= right){
            if(!(arr.get(left) == arr.get(right))){                
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    private static boolean isValid(char c){
        if((c >= 'a'&& c<='z') || (c>='A'&& c<='Z') ||(c>='0'&& c<='9')){
            return true;
        }
        return false;
    }
}
