class Solution {
    private int total;
    private Set<String> seen;
    private StringBuilder sb;
    public String crackSafe(int n, int k) {
        if (n == 1 && k == 1) {
            return "0";
        }
        total = 1;
        for (int i = 0; i < n; i++) {
            total *= k;
        }
        seen = new HashSet<String>();
        sb = new StringBuilder();
        StringBuilder start = new StringBuilder();
        for (int i = 0; i < n - 1; i++) {
            start.append('0');
        }
        String startStr = start.toString();
        sb.append(startStr);
        dfs(startStr, n, k);
        return sb.toString();
    }
    private boolean dfs(String node, int n, int k) {
        for (int d = 0; d < k; d++) {
            String nextEdge = node + d;
            if (!seen.contains(nextEdge)) {
                seen.add(nextEdge);
                sb.append(d);
                if (seen.size() == total) {
                    return true;
                }
                if (dfs(nextEdge.substring(1), n, k)) {
                    return true;
                }
                seen.remove(nextEdge);
                sb.setLength(sb.length() - 1);
            }
        }
        return false;
    }
}