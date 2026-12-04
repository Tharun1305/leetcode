
class AllOne {
    class Node {
        int count;
        Set<String> keys=new HashSet<>();
        Node prev,next;

        Node(int count) {
            this.count=count;
        }

        Node insertAfter(Node node) {
            node.prev=this;
            node.next=next;
            next.prev=node;
            next=node;
            return node;
        }

        void remove() {
            prev.next=next;
            next.prev=prev;
        }
    }

    Node head,tail;
    Map<String,Node> map;

    public AllOne() {
        head=new Node(0);
        tail=new Node(0);
        head.next=tail;
        tail.prev=head;
        map=new HashMap<>();
    }

    public void inc(String key) {
        Node cur=map.get(key);
        if(cur==null) {
            Node target=head.next;
            if(target==tail||target.count>1) target=head.insertAfter(new Node(1));
            target.keys.add(key);
            map.put(key,target);
        } else {
            int count=cur.count+1;
            Node target=cur.next;
            if(target==tail||target.count!=count) target=cur.insertAfter(new Node(count));
            target.keys.add(key);
            map.put(key,target);
            cur.keys.remove(key);
            if(cur.keys.isEmpty()) cur.remove();
        }
    }

    public void dec(String key) {
        Node cur=map.get(key);
        if(cur==null) return;
        cur.keys.remove(key);
        if(cur.count==1) map.remove(key);
        else {
            int count=cur.count-1;
            Node target=cur.prev;
            if(target==head||target.count!=count) target=target.insertAfter(new Node(count));
            target.keys.add(key);
            map.put(key,target);
        }
        if(cur.keys.isEmpty()) cur.remove();
    }

    public String getMaxKey() {
        return tail.prev==head?"":tail.prev.keys.iterator().next();
    }

    public String getMinKey() {
        return head.next==tail?"":head.next.keys.iterator().next();
    }
}
