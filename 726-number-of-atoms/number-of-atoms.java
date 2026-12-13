class Solution {
    private int idx;
    public String countOfAtoms(String formula) {
        idx = 0;
        Map<String, Integer> map = parse(formula, formula.length());
        TreeMap<String, Integer> sortedMap = new TreeMap<>(map);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : sortedMap.entrySet()) {
            sb.append(entry.getKey());
            if (entry.getValue() > 1) {
                sb.append(entry.getValue());
            }
        }
        return sb.toString();
    }
    private Map<String, Integer> parse(String formula, int n) {
        Map<String, Integer> curr = new HashMap<>();
        while (idx < n) {
            char ch = formula.charAt(idx);
            if (ch == '(') {
                idx++;
                Map<String, Integer> inner = parse(formula, n);
                int mult = readNumber(formula, n);
                for (Map.Entry<String, Integer> entry : inner.entrySet()) {
                    curr.put(entry.getKey(), curr.getOrDefault(entry.getKey(), 0) + entry.getValue() * mult);
                }
            } else if (ch == ')') {
                idx++;
                return curr;
            } else {
                int start = idx;
                idx++;
                while (idx < n && Character.isLowerCase(formula.charAt(idx))) {
                    idx++;
                }
                String name = formula.substring(start, idx);
                int count = readNumber(formula, n);
                curr.put(name, curr.getOrDefault(name, 0) + count);
            }
        }
        return curr;
    }
    private int readNumber(String formula, int n) {
        int start = idx;
        while (idx < n && Character.isDigit(formula.charAt(idx))) {
            idx++;
        }
        return start < idx ? Integer.parseInt(formula.substring(start, idx)) : 1;
    }
}