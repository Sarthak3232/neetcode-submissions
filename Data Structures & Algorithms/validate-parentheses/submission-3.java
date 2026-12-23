class Solution {

    private static boolean isOpen(char c){
        char[] arr = {'{', '(', '['};
        for(char a: arr){
            if (a == c){return true;}
        }
        return false;
    }
    private static boolean isPair(char open, char close){
        System.out.println(close);
        switch(open){
            case '[':
                return close == ']';
            case '{':
                return close == '}';
            case '(':
                return close == ')';
            default:
                return false;
        }

    }
    public boolean isValid(String s) {
        if(s.length() %2 != 0){
            return false;
        }
        Stack<Character> stack = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            char c= s.toCharArray()[i];
            if(isOpen(c)){
                System.out.println("isopen:" + c);
                stack.push(c);
            }else{
                if(stack.size() != 0){
                    if(isPair(stack.pop(), c)){
                        System.out.println("ispair");
                    }else{
                        return false;
                    }
                }else{
                    return false;
                }

            }
        }
        if(stack.size()!= 0){
            return false;
        }
        return true;
    }

}
