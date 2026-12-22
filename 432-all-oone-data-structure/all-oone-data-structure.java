class AllOne {
    class Node {
        int cnt;
        Set<String> keys=new HashSet<>();
        Node prev,next;
        Node(int c){cnt=c;}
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
        if(map.containsKey(key)){
            Node cur=map.get(key),nxt=cur.next;
            if(nxt==tail||nxt.cnt!=cur.cnt+1)nxt=insertAfter(cur,cur.cnt+1);
            nxt.keys.add(key);
            map.put(key,nxt);
            cur.keys.remove(key);
            if(cur.keys.isEmpty())remove(cur);
        }else{
            Node first=head.next;
            if(first==tail||first.cnt!=1)first=insertAfter(head,1);
            first.keys.add(key);
            map.put(key,first);
        }
    }
    public void dec(String key) {
        Node cur=map.get(key);
        if(cur.cnt==1)map.remove(key);
        else{
            Node pre=cur.prev;
            if(pre==head||pre.cnt!=cur.cnt-1)pre=insertAfter(pre,cur.cnt-1);
            pre.keys.add(key);
            map.put(key,pre);
        }
        cur.keys.remove(key);
        if(cur.keys.isEmpty())remove(cur);
    }
    public String getMaxKey() {
        return tail.prev==head?"":tail.prev.keys.iterator().next();
    }
    public String getMinKey() {
        return head.next==tail?"":head.next.keys.iterator().next();
    }
    Node insertAfter(Node prevNode,int cnt){
        Node node=new Node(cnt);
        node.prev=prevNode;
        node.next=prevNode.next;
        prevNode.next.prev=node;
        prevNode.next=node;
        return node;
    }
    void remove(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }
}