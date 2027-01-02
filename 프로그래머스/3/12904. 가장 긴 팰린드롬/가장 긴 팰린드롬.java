class Solution
{
    int max = 1;
    public int solution(String s)
    {        
        // i는 중앙값, j는 중앙값을 기준으로 펼쳐질 수 있는 거리
        for(int i=0; i<s.length(); i++) {
            for(int j=1; j<=s.length()/2; j++) {
                // 중앙값이 한 자리 기준 i번째가 중심
                int left = i-j;
                int right = i+j;
                
                if(left < 0 || right >= s.length()) break;
                
                if(s.charAt(left) == s.charAt(right)) {
                    max = max < (right - left + 1) ? (right - left + 1) : max;
                } else break;
            }
            
            if(i<s.length() - 1 && s.charAt(i) == s.charAt(i+1)) {
                if(max < 2) max = 2;
                
                for(int j=1; j<s.length()/2; j++) {
                    // 중앙값이 두개로 중심이 되는 기준
                    int left = i-j;
                    int right = i+1+j;
                    
                    if(left < 0 || right >= s.length()) break;
                    
                    if(s.charAt(left) == s.charAt(right)) {
                        max = max < (right - left + 1) ? (right - left + 1) : max;
                    } else break;
                }
            }
        }
        
        return max;
    }
}