class Solution {
    private int idx;
    public List<String> basicCalculatorIV(String expression, String[] evalvars, int[] evalints) {
        Map<String, Integer> evalMap = new HashMap<>();
        for (int i = 0; i < evalvars.length; i++) {
            evalMap.put(evalvars[i], evalints[i]);
        }
        idx = 0;
        Poly ans = parseExpr(expression, expression.length(), evalMap);
        return ans.toList();
    }
    private Poly parseExpr(String expr, int n, Map<String, Integer> evalMap) {
        Poly res = parseTerm(expr, n, evalMap);
        while (idx < n) {
            skipSpaces(expr, n);
            if (idx >= n) {
                break;
            }
            char op = expr.charAt(idx);
            if (op == '+') {
                idx++;
                res = res.add(parseTerm(expr, n, evalMap));
            } else if (op == '-') {
                idx++;
                res = res.sub(parseTerm(expr, n, evalMap));
            } else {
                break;
            }
        }
        return res;
    }
    private Poly parseTerm(String expr, int n, Map<String, Integer> evalMap) {
        Poly res = parseFactor(expr, n, evalMap);
        while (idx < n) {
            skipSpaces(expr, n);
            if (idx < n && expr.charAt(idx) == '*') {
                idx++;
                res = res.mul(parseFactor(expr, n, evalMap));
            } else {
                break;
            }
        }
        return res;
    }
    private Poly parseFactor(String expr, int n, Map<String, Integer> evalMap) {
        skipSpaces(expr, n);
        char ch = expr.charAt(idx);
        if (ch == '(') {
            idx++;
            Poly res = parseExpr(expr, n, evalMap);
            skipSpaces(expr, n);
            if (idx < n && expr.charAt(idx) == ')') {
                idx++;
            }
            return res;
        }
        if (Character.isDigit(ch)) {
            int val = 0;
            while (idx < n && Character.isDigit(expr.charAt(idx))) {
                val = val * 10 + (expr.charAt(idx) - '0');
                idx++;
            }
            Poly p = new Poly();
            if (val != 0) {
                p.terms.put(Collections.emptyList(), val);
            }
            return p;
        }
        int start = idx;
        while (idx < n && Character.isLetter(expr.charAt(idx))) {
            idx++;
        }
        String var = expr.substring(start, idx);
        Poly p = new Poly();
        if (evalMap.containsKey(var)) {
            int val = evalMap.get(var);
            if (val != 0) {
                p.terms.put(Collections.emptyList(), val);
            }
        } else {
            p.terms.put(Collections.singletonList(var), 1);
        }
        return p;
    }
    private void skipSpaces(String expr, int n) {
        while (idx < n && expr.charAt(idx) == ' ') {
            idx++;
        }
    }
    private static class Poly {
        Map<List<String>, Integer> terms = new HashMap<>();
        Poly add(Poly other) {
            Poly res = new Poly();
            res.terms.putAll(this.terms);
            for (Map.Entry<List<String>, Integer> entry : other.terms.entrySet()) {
                int sum = res.terms.getOrDefault(entry.getKey(), 0) + entry.getValue();
                if (sum == 0) {
                    res.terms.remove(entry.getKey());
                } else {
                    res.terms.put(entry.getKey(), sum);
                }
            }
            return res;
        }
        Poly sub(Poly other) {
            Poly res = new Poly();
            res.terms.putAll(this.terms);
            for (Map.Entry<List<String>, Integer> entry : other.terms.entrySet()) {
                int diff = res.terms.getOrDefault(entry.getKey(), 0) - entry.getValue();
                if (diff == 0) {
                    res.terms.remove(entry.getKey());
                } else {
                    res.terms.put(entry.getKey(), diff);
                }
            }
            return res;
        }
        Poly mul(Poly other) {
            Poly res = new Poly();
            for (Map.Entry<List<String>, Integer> e1 : this.terms.entrySet()) {
                for (Map.Entry<List<String>, Integer> e2 : other.terms.entrySet()) {
                    List<String> merged = new ArrayList<>(e1.getKey().size() + e2.getKey().size());
                    merged.addAll(e1.getKey());
                    merged.addAll(e2.getKey());
                    Collections.sort(merged);
                    int prod = e1.getValue() * e2.getValue();
                    int sum = res.terms.getOrDefault(merged, 0) + prod;
                    if (sum == 0) {
                        res.terms.remove(merged);
                    } else {
                        res.terms.put(merged, sum);
                    }
                }
            }
            return res;
        }
        List<String> toList() {
            List<List<String>> keys = new ArrayList<>(terms.keySet());
            Collections.sort(keys, (a, b) -> {
                if (a.size() != b.size()) {
                    return b.size() - a.size();
                }
                for (int i = 0; i < a.size(); i++) {
                    int cmp = a.get(i).compareTo(b.get(i));
                    if (cmp != 0) {
                        return cmp;
                    }
                }
                return 0;
            });
            List<String> out = new ArrayList<>(keys.size());
            for (List<String> key : keys) {
                int coeff = terms.get(key);
                if (coeff == 0) {
                    continue;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(coeff);
                for (String v : key) {
                    sb.append('*').append(v);
                }
                out.add(sb.toString());
            }
            return out;
        }
    }
}