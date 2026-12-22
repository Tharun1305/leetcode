class Solution {
    public int calculate(String s) {
        Stack<Integer> st=new Stack<>();
        int n=s.length(),num=0;
        char op='+';
        for(int i=0;i<n;++i){
            char c=s.charAt(i);
            if(Character.isDigit(c)) num=num*10+c-'0';
            if((!Character.isDigit(c)&&c!=' ')||i==n-1){
                if(op=='+') st.push(num);
                else if(op=='-') st.push(-num);
                else if(op=='*') st.push(st.pop()*num);
                else st.push(st.pop()/num);
                op=c;
                num=0;
            }
        }
        int ans=0;
        while(!st.isEmpty()) ans+=st.pop();
        return ans;
    }
}