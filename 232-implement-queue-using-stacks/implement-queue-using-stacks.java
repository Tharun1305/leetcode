class MyQueue {
    Stack<Integer> s=new Stack<>(),t=new Stack<>();

    public MyQueue() {}

    public void push(int x) {
        s.push(x);
    }

    public int pop() {
        if(t.isEmpty()) while(!s.isEmpty()) t.push(s.pop());
        return t.pop();
    }

    public int peek() {
        if(t.isEmpty()) while(!s.isEmpty()) t.push(s.pop());
        return t.peek();
    }

    public boolean empty() {
        return s.isEmpty()&&t.isEmpty();
    }
}