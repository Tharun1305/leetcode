class Skiplist {
    static final int MAX = 16;
    static class Node {
        int val;
        Node[] next;
        Node(int val, int level) {
            this.val = val;
            next = new Node[level];
        }
    }

    Node head = new Node(-1, MAX);
    Random random = new Random();

    public Skiplist() {}

    int getLevel() {
        int level = 1;
        while (level < MAX && random.nextInt(2) == 1) ++level;
        return level;
    }

    public boolean search(int target) {
        Node curr = head;
        for (int i = MAX - 1; i >= 0; --i)
            while (curr.next[i] != null && curr.next[i].val < target) curr = curr.next[i];
        curr = curr.next[0];
        return curr != null && curr.val == target;
    }

    public void add(int num) {
        Node[] update = new Node[MAX];
        Node curr = head;
        for (int i = MAX - 1; i >= 0; --i) {
            while (curr.next[i] != null && curr.next[i].val < num) curr = curr.next[i];
            update[i] = curr;
        }
        Node node = new Node(num, getLevel());
        for (int i = 0; i < node.next.length; ++i) {
            node.next[i] = update[i].next[i];
            update[i].next[i] = node;
        }
    }

    public boolean erase(int num) {
        Node[] update = new Node[MAX];
        Node curr = head;
        for (int i = MAX - 1; i >= 0; --i) {
            while (curr.next[i] != null && curr.next[i].val < num) curr = curr.next[i];
            update[i] = curr;
        }
        curr = curr.next[0];
        if (curr == null || curr.val != num) return false;
        for (int i = 0; i < curr.next.length; ++i) update[i].next[i] = curr.next[i];
        return true;
    }
}