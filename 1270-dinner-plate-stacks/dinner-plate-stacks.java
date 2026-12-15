class DinnerPlates {
    List<Deque<Integer>> stacks = new ArrayList<>();
    PriorityQueue<Integer> available = new PriorityQueue<>();
    int capacity;

    public DinnerPlates(int capacity) {
        this.capacity = capacity;
    }

    public void push(int val) {
        while (!available.isEmpty() && (available.peek() >= stacks.size() || stacks.get(available.peek()).size() == capacity)) available.poll();
        if (available.isEmpty()) {
            stacks.add(new ArrayDeque<>());
            available.offer(stacks.size() - 1);
        }
        int i = available.peek();
        stacks.get(i).push(val);
        if (stacks.get(i).size() == capacity) available.poll();
    }

    public int pop() {
        while (!stacks.isEmpty() && stacks.get(stacks.size() - 1).isEmpty()) stacks.remove(stacks.size() - 1);
        return stacks.isEmpty() ? -1 : popAtStack(stacks.size() - 1);
    }

    public int popAtStack(int index) {
        if (index >= stacks.size() || stacks.get(index).isEmpty()) return -1;
        int val = stacks.get(index).pop();
        available.offer(index);
        return val;
    }
}