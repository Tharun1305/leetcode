class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> ans = new ArrayList<>();
        if (s.length() < 4 || s.length() > 12) return ans;
        dfs(s, 0, 0, new StringBuilder(), ans);
        return ans;
    }
    private void dfs(String s, int idx, int parts, StringBuilder sb, List<String> ans) {
        if (parts == 4) {
            if (idx == s.length()) ans.add(sb.toString());
            return;
        }
        int len = sb.length();
        for (int i = 1; i <= 3 && idx + i <= s.length(); ++i) {
            if (i > 1 && s.charAt(idx) == '0') break;
            String seg = s.substring(idx, idx + i);
            if (Integer.parseInt(seg) > 255) break;
            if (parts > 0) sb.append('.');
            sb.append(seg);
            dfs(s, idx + i, parts + 1, sb, ans);
            sb.setLength(len);
        }
    }
}