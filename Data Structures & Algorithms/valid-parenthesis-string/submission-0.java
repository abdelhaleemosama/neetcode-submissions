class Solution {
    public boolean checkValidString(String s) {
        Stack<Integer> stack = new Stack<>();
        Stack<Integer> stars = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                stack.push(i);
            } else if (c == '*') {
                stars.push(i);
            } else {
                if (stack.isEmpty()) {
                    if (stars.isEmpty())
                        return false;
                    else {
                        stars.pop();
                    }
                } else
                    stack.pop();
            }
        }

        while (!stack.isEmpty() && !stars.isEmpty()) {
            if (stars.pop() < stack.pop()) {
                return false;
            }
        }

        return stack.isEmpty();
    }
}
