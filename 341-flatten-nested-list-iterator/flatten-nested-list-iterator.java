public class NestedIterator implements Iterator<Integer> {
    private final Deque<NestedInteger> s=new ArrayDeque<>();
    public NestedIterator(List<NestedInteger> nestedList) {
        for(int i=nestedList.size()-1;i>=0;--i) s.push(nestedList.get(i));
    }
    public Integer next() {
        return s.pop().getInteger();
    }
    public boolean hasNext() {
        while(!s.isEmpty()) {
            NestedInteger n=s.peek();
            if(n.isInteger()) return true;
            s.pop();
            List<NestedInteger> l=n.getList();
            for(int i=l.size()-1;i>=0;--i) s.push(l.get(i));
        }
        return false;
    }
}