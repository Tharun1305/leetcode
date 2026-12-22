public class NestedIterator implements Iterator<Integer> {
    Stack<Iterator<NestedInteger>> s=new Stack<>();
    public NestedIterator(List<NestedInteger> nestedList) {
        s.push(nestedList.iterator());
    }
    public Integer next() {
        hasNext();
        return s.peek().next().getInteger();
    }
    public boolean hasNext() {
        while(!s.isEmpty()) {
            if(!s.peek().hasNext()) s.pop();
            else {
                NestedInteger x=s.peek().next();
                if(x.isInteger()) {
                    List<NestedInteger> a=new ArrayList<>();
                    a.add(x);
                    s.push(a.iterator());
                    return true;
                }
                s.push(x.getList().iterator());
            }
        }
        return false;
    }
}