class Solution {
    public int calPoints(String[] arr) {
        int n = arr.length;
        Stack <Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            String s = arr[i];
            if(s.equals("C")) st.pop();
            else if(s.equals("D")) {
                int c =st.peek();
                c=c*2;
                st.push(c);
            }
            else if(s.equals("+")){
                int top = st.pop();
                int look = st.peek();
                int sum=top+look;
                st.push(top);
                st.push(sum);
            }
            else{
                int num = Integer.parseInt(arr[i]);
                st.push(num);
            }

        }
        int sum =0;
        while(!st.isEmpty()) sum+=st.pop();
        return sum;
        
    }
}