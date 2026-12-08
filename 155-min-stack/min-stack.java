class MinStack {
    private java.util.Deque<Integer> stack;
    private java.util.Deque<Integer> minStack;

    public MinStack() {
        stack = new java.util.ArrayDeque<>();
        minStack = new java.util.ArrayDeque<>();
    }

    public void push(int value) {
        stack.push(value);
        if (minStack.isEmpty() || value <= minStack.peek()) {
            minStack.push(value);
        }
    }

    public void pop() {
        int removed = stack.pop();
        if (removed == minStack.peek()) {
            minStack.pop();
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}