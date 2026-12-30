class Solution {
    
    public String solution(String p) {
        if(p.equals("")) return "";
        
        // 1. p가 올바른 문자열인지 검사
        if(isCorrectString(p)) {
            return p;
        } else{
            int index = minimizeBalanceString(p);
            // 2. u를 최소한의 균형잡힌 문자열로 파싱해야됨. 뭔가 재귀로 될 것 같은디.
            String u = new String(p.substring(0, index + 1));
            String v = new String(p.substring(index + 1, p.length()));
            
            // 3-1. 문자열 u가 올바른 괄호 문자열일 경우
            if(isCorrectString(u)) {
                return u + solution(v);
            } else {
                // 3-2. 문자열 u가 올바른 괄호 문자열이 아닐 경우
                StringBuilder n = new StringBuilder();
                n.append('(');
                n.append(solution(v));
                n.append(')');
                
                u = u.substring(1, u.length()-1);
                n.append(flipString(u));
                return n.toString();
            }
        }
    }
    
    private boolean isCorrectString(String p) {
        int count = 0;
        
        for(char c : p.toCharArray()) {
            if(c == '(') count++;
            else {
                if(count == 0) return false;
                count--;
            }
        }
        
        return true;
    }
    
    private int minimizeBalanceString(String p) {
        int count = 0;
        
        for(int i=0; i<p.length(); i++) {
            char c = p.charAt(i);
            if(c == '(') count++;
            else count--;
            
            if(i > 0 && count == 0) {
                return i;
            }
        }
        
        return 0;
    }
    
    private String flipString(String u) {
        String temp = "";
        for(char c : u.toCharArray()) {
            if(c == '(') temp += ')';
            else temp += '(';
        }
        
        return temp;
    }
}