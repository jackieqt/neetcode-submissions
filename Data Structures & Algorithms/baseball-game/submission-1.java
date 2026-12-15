class Solution {

    class Stack {
        private ArrayList<Integer> stack = new ArrayList<Integer>();

        public void push(int n) {
            stack.add(n);
        }

        public int peek() {
            return stack.get(stack.size() - 1);
        }

        public int pop() {
            return stack.remove(stack.size() - 1);
        }

        public int size() {
            return stack.size();
        }

    }

    public int calPoints(String[] operations) {

        Stack stack = new Stack();
        
        for(String op: operations) {
            if (op.equals("+")) {
                int top = stack.pop();
                int newTop = top + stack.peek();
                stack.push(top);
                stack.push(newTop);
            }
            else if (op.equals("D")) {
                int top = stack.peek();
                stack.push(top * 2);
            }
            else if (op.equals("C")) {
                stack.pop();
            }
            else {
                stack.push(Integer.parseInt(op));
            }
        }

        int sum = 0;
        while (stack.size() > 0) {
            sum += stack.pop();
        }

        return sum;
    }
    
}