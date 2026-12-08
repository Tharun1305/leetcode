class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) return null;
        Map<Node, Node> visited = new HashMap<>();
        Deque<Node> queue = new ArrayDeque<>();
        visited.put(node, new Node(node.val));
        queue.offerLast(node);
        while (!queue.isEmpty()) {
            Node curr = queue.pollFirst();
            Node cloneCurr = visited.get(curr);
            for (int i = 0; i < curr.neighbors.size(); ++i) {
                Node neighbor = curr.neighbors.get(i);
                if (!visited.containsKey(neighbor)) {
                    visited.put(neighbor, new Node(neighbor.val));
                    queue.offerLast(neighbor);
                }
                cloneCurr.neighbors.add(visited.get(neighbor));
            }
        }
        return visited.get(node);
    }
}