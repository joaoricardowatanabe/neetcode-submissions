class Solution {
    public boolean isValid(String s) {
        Stack<String> stack = new Stack<>();

        for (String letter : s.split("")) {
            if (letter.equals("(")) {
                stack.push(")");
            } else if (letter.equals("[")) {
                stack.push("]");
            } else if (letter.equals("{")) {
                stack.push("}");
            } else {
                if (stack.isEmpty() || !stack.pop().equals(letter))
                    return false;
            }
        }
        return stack.isEmpty();
    }
}
