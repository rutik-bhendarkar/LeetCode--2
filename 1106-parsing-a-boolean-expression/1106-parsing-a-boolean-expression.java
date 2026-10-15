
import java.util.*;

class Solution {
    public boolean parseBoolExpr(String expression) {
        Stack<Character> stack = new Stack<>();

        for (char ch : expression.toCharArray()) {
            if (ch == ')') {
                boolean hasTrue = false;
                boolean hasFalse = false;

                while (!stack.isEmpty() && stack.peek() != '(') {
                    char val = stack.pop();

                    if (val == 't') hasTrue = true;
                    if (val == 'f') hasFalse = true;
                }

                stack.pop(); // Remove '('

                char operator = stack.pop();

                boolean result;

                if (operator == '&') {
                    result = !hasFalse;
                } else if (operator == '|') {
                    result = hasTrue;
                } else { // '!'
                    result = !hasTrue;
                }

                stack.push(result ? 't' : 'f');

            } else if (ch != ',') {
                stack.push(ch);
            }
        }

        return stack.peek() == 't';
    }
}

