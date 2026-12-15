class MinStack {

    private ArrayList<Integer> stack;
    private ArrayList<Integer> minStack;

    public MinStack() {
        this.stack = new ArrayList<Integer>();
        this.minStack = new ArrayList<Integer>();
    }
    
    public void push(int val) {
        stack.add(val);
        if (minStack.isEmpty() || val <= minStack.get(minStack.size() - 1)) {
            minStack.add(val);
        } else {
            minStack.add(minStack.get(minStack.size() - 1));
        }
    }
    
    public void pop() {
        if (stack.size() > 0) {
            stack.remove(stack.size() - 1);
            minStack.remove(minStack.size() - 1);
        }
    }
    
    public int top() {
        return stack.get(stack.size() - 1);
    }
    
    public int getMin() {
        return minStack.get(minStack.size() - 1);
    }
}