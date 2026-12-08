class WordDictionary {
    private static class Node {
        Node[] children = new Node[26];
        boolean isEnd;
    }

    private final Node root;

    public WordDictionary() {
        this.root = new Node();
    }

    public void addWord(String word) {
        Node curr = root;
        for (int i = 0, n = word.length(); i < n; ++i) {
            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null) curr.children[idx] = new Node();
            curr = curr.children[idx];
        }
        curr.isEnd = true;
    }

    public boolean search(String word) {
        return dfs(word, 0, root);
    }

    private boolean dfs(String word, int pos, Node curr) {
        if (curr == null) return false;
        if (pos == word.length()) return curr.isEnd;
        char c = word.charAt(pos);
        if (c == '.') {
            for (int i = 0; i < 26; ++i) {
                if (curr.children[i] != null && dfs(word, pos + 1, curr.children[i])) return true;
            }
            return false;
        }
        return dfs(word, pos + 1, curr.children[c - 'a']);
    }
}
