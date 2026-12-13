class WordFilter {
    private TrieNode root;
    public WordFilter(String[] words) {
        root = new TrieNode();
        for (int idx = 0; idx < words.length; idx++) {
            String word = words[idx];
            int len = word.length();
            String combined = word + "{" + word;
            for (int i = 0; i <= len; i++) {
                TrieNode curr = root;
                curr.weight = idx;
                for (int j = i; j < combined.length(); j++) {
                    char ch = combined.charAt(j);
                    int slot = ch - 'a';
                    if (ch == '{') {
                        slot = 26;
                    }
                    if (curr.children[slot] == null) {
                        curr.children[slot] = new TrieNode();
                    }
                    curr = curr.children[slot];
                    curr.weight = idx;
                }
            }
        }
    }
    public int f(String pref, String suff) {
        TrieNode curr = root;
        String query = suff + "{" + pref;
        for (int i = 0; i < query.length(); i++) {
            char ch = query.charAt(i);
            int slot = ch - 'a';
            if (ch == '{') {
                slot = 26;
            }
            if (curr.children[slot] == null) {
                return -1;
            }
            curr = curr.children[slot];
        }
        return curr.weight;
    }
    private static class TrieNode {
        TrieNode[] children = new TrieNode[27];
        int weight = -1;
    }
}