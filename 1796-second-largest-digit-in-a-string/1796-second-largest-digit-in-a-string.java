class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int smax = -1;
        int n = s.length();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int val = ch -'0';
                if(val>max){
                    smax = max;
                    max=val;
                }
                else if(val==max) continue;
                else if(val>smax) smax=val;
            }
        }
        return smax;
        
    }
}