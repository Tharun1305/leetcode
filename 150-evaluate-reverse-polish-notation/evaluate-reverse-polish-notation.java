class Solution {
    public int evalRPN(String[] tokens) {
        java.util.Deque<Integer> stack = new java.util.ArrayDeque<>();
        for (int i = 0; i < tokens.length; ++i) {
            String t = tokens[i];
            if (t.length() == 1 && (t.charAt(0) == '+' || t.charAt(0) == '-' || t.charAt(0) == '*' || t.charAt(0) == '/')) {
                int b = stack.pollLast();
                int a = stack.pollLast();
                if (t.charAt(0) == '+') stack.offerLast(a + b);
                else if (t.charAt(0) == '-') stack.offerLast(a - b);
                else if (t.charAt(0) == '*') stack.offerLast(a * b);
                else stack.offerLast(a / b);
            } else {
                stack.offerLast(Integer.parseInt(t));
            }
        }
        return stack.pollLast();
    }
}