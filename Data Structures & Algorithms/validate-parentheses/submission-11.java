class Solution {
    class Stack {
        private ArrayList<Character> stack = new ArrayList<Character>();

        public void push(Character c) {
            stack.add(c);
        }

        public Character peek() {
            return stack.get(stack.size() - 1);
        }

        public Character pop() {
            return stack.remove(stack.size() - 1);
        }

        public int size() {
            return stack.size();
        }

    }

    public boolean isValid(String s) {
        Stack stack = new Stack();

        int i = 0;
        while (i < s.length()) {
            if (s.charAt(i) == '[') {
                stack.push(s.charAt(i));
            }
            else if (s.charAt(i) == '(') {
                stack.push(s.charAt(i));
            }
            else if (s.charAt(i) == '{') {
                stack.push(s.charAt(i));
            }
            else if (s.charAt(i) == ']' && stack.size() > 0 && stack.peek() == '[') {
                stack.pop();
            }
            else if (s.charAt(i) == ')' && stack.size() > 0 && stack.peek() == '(') {
                stack.pop();
            }
            else if (s.charAt(i) == '}' && stack.size() > 0 && stack.peek() == '{') {
                stack.pop();
            }
            else {
                return false;
            }
            i++;
        }

        return stack.size() == 0;
    }
}
