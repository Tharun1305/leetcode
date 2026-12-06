class Trie {
    private static class Node {
        Node[] children=new Node[26];
        boolean isEnd;
    }

    private final Node root;

    public Trie() {
        root=new Node();
    }

    public void insert(String word) {
        Node curr=root;
        for(int i=0;i<word.length();++i){
            int idx=word.charAt(i)-'a';
            if(curr.children[idx]==null) curr.children[idx]=new Node();
            curr=curr.children[idx];
        }
        curr.isEnd=true;
    }

    public boolean search(String word) {
        Node node=findNode(word);
        return node!=null&&node.isEnd;
    }

    public boolean startsWith(String prefix) {
        return findNode(prefix)!=null;
    }

    private Node findNode(String str){
        Node curr=root;
        for(int i=0;i<str.length();++i){
            int idx=str.charAt(i)-'a';
            if(curr.children[idx]==null) return null;
            curr=curr.children[idx];
        }
        return curr;
    }
}