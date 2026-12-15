class Solution {
    public boolean parseBoolExpr(String expression) {
        Stack<Character> stack = new Stack<>();

        for (char c : expression.toCharArray()) {
            if (c == ')') {
                int t = 0, f = 0;

                while (stack.peek() != '(') {
                    char ch = stack.pop();
                    if (ch == 't') ++t;
                    else if (ch == 'f') ++f;
                }

                stack.pop();
                char op = stack.pop();

                if (op == '!') stack.push(t == 1 ? 'f' : 't');
                else if (op == '&') stack.push(f == 0 ? 't' : 'f');
                else stack.push(t > 0 ? 't' : 'f');

            } else if (c != ',') {
                stack.push(c);
            }
        }

        return stack.pop() == 't';
    }
}