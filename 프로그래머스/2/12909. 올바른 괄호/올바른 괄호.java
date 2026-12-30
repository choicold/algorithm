import java.util.ArrayDeque;

class Solution {
    boolean solution(String s) {
        boolean answer = true;
        
        ArrayDeque<Character> stack = new ArrayDeque<Character>();
        for(char c : s.toCharArray()) {
            if(c == '(') {
                stack.push('(');
            } else if(c == ')' && !stack.isEmpty()) {
                stack.pop();
            } else {
                stack.push(')');
                break;
            }
        }
        
        if(!stack.isEmpty()) answer = false;
        else answer = true;
        
        return answer;
    }
}