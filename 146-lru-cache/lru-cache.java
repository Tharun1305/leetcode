class LRUCache {
    class Node {
        int k,v;
        Node p,n;
        Node(int k,int v) {
            this.k=k;
            this.v=v;
        }
    }
    int c;
    HashMap<Integer,Node> m=new HashMap<>();
    Node h=new Node(0,0),t=new Node(0,0);
    public LRUCache(int capacity) {
        c=capacity;
        h.n=t;
        t.p=h;
    }
    void remove(Node x) {
        x.p.n=x.n;
        x.n.p=x.p;
    }
    void insert(Node x) {
        x.n=h.n;
        x.p=h;
        h.n.p=x;
        h.n=x;
    }
    public int get(int key) {
        if(!m.containsKey(key)) return -1;
        Node x=m.get(key);
        remove(x);
        insert(x);
        return x.v;
    }
    public void put(int key,int value) {
        if(m.containsKey(key)) {
            Node x=m.get(key);
            remove(x);
            x.v=value;
            insert(x);
        } else {
            if(m.size()==c) {
                Node x=t.p;
                remove(x);
                m.remove(x.k);
            }
            Node x=new Node(key,value);
            insert(x);
            m.put(key,x);
        }
    }
}