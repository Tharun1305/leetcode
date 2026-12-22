class Solution {
    HashMap<Node,Node> m=new HashMap<>();
    public Node cloneGraph(Node node) {
        if(node==null) return null;
        if(m.containsKey(node)) return m.get(node);
        Node n=new Node(node.val);
        m.put(node,n);
        for(Node x:node.neighbors) n.neighbors.add(cloneGraph(x));
        return n;
    }
}