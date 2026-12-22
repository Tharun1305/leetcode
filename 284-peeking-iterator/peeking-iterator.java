class PeekingIterator implements Iterator<Integer> {
    private Iterator<Integer> it;
    private Integer next;

    public PeekingIterator(Iterator<Integer> iterator) {
        it=iterator;
        if(it.hasNext()) next=it.next();
    }

    public Integer peek() {
        return next;
    }

    @Override
    public Integer next() {
        Integer x=next;
        next=it.hasNext()?it.next():null;
        return x;
    }

    @Override
    public boolean hasNext() {
        return next!=null;
    }
}