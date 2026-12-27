class Solution {
    public boolean isValid(String s) {
        int n = s.length();
        
        // odd length
        if(n%2!=0) return false;
        Stack <Character> st = new Stack<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(ch=='('||
            ch=='{'||
            ch=='[') st.push(ch);
            else{
                if(st.size()==0) return false;
                char top = st.peek();
                if(sameSty(ch,top)) st.pop();
                else return false;
            }
        }
        return st.size()==0;

        
    }
    public boolean sameSty(char ch, char top){
        if(top=='{' && ch=='}') return true;
        if(top=='[' && ch ==']') return true;
        if(top=='(' && ch ==')') return true;
        return false;
    }
}