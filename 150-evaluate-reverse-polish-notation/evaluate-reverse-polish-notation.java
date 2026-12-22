class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> s=new Stack<>();
        for(String x:tokens) {
            if(x.equals("+")) s.push(s.pop()+s.pop());
            else if(x.equals("-")) {
                int b=s.pop(),a=s.pop();
                s.push(a-b);
            }
            else if(x.equals("*")) s.push(s.pop()*s.pop());
            else if(x.equals("/")) {
                int b=s.pop(),a=s.pop();
                s.push(a/b);
            }
            else s.push(Integer.parseInt(x));
        }
        return s.pop();
    }
}