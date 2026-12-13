class Solution {
    private int idx;
    public int evaluate(String expression) {
        idx=0;
        return parse(expression.toCharArray(), expression.length(), new ArrayDeque<Map<String, Integer>>());
    }
    private int parse(char[] expr, int n, ArrayDeque<Map<String, Integer>> scopes) {
        while (idx < n && expr[idx] == ' ') {
            idx++;
        }
        if (expr[idx] == '(') {
            idx++;
            while (idx < n && expr[idx] == ' ') {
                idx++;
            }
            String op=readToken(expr, n);
            int res=0;
            if (op.charAt(0) == 'a') {
                res=parse(expr, n, scopes) + parse(expr, n, scopes);
            } else if (op.charAt(0) == 'm') {
                res=parse(expr, n, scopes) * parse(expr, n, scopes);
            } else {
                Map<String, Integer> localScope=new HashMap<String, Integer>();
                scopes.addLast(localScope);
                while (true) {
                    while (idx < n && expr[idx] == ' ') {
                        idx++;
                    }
                    if (expr[idx] == '(') {
                        res=parse(expr, n, scopes);
                        break;
                    }
                    String token=readToken(expr, n);
                    while (idx < n && expr[idx] == ' ') {
                        idx++;
                    }
                    if (expr[idx] == ')') {
                        res=evalAtom(token, scopes);
                        break;
                    }
                    localScope.put(token, parse(expr, n, scopes));
                }
                scopes.removeLast();
            }
            while (idx < n && expr[idx] == ' ') {
                idx++;
            }
            if (idx < n && expr[idx] == ')') {
                idx++;
            }
            return res;
        }
        return evalAtom(readToken(expr, n), scopes);
    }
    private String readToken(char[] expr, int n) {
        int start=idx;
        while (idx < n && expr[idx] != ' ' && expr[idx] != ')') {
            idx++;
        }
        return new String(expr, start, idx - start);
    }
    private int evalAtom(String token, ArrayDeque<Map<String, Integer>> scopes) {
        char first=token.charAt(0);
        if (first == '-' || (first >= '0' && first <= '9')) {
            return Integer.parseInt(token);
        }
        Iterator<Map<String, Integer>> it=scopes.descendingIterator();
        while (it.hasNext()) {
            Integer val=it.next().get(token);
            if (val != null) {
                return val;
            }
        }
        return 0;
    }
}
