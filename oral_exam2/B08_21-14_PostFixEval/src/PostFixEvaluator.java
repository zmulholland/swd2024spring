/**
 *
 *
 * @author Zack Mulholland
 */

import datastructures.StackComposition;

public class PostFixEvaluator {
    private final StackComposition<Integer> stack;

    public PostFixEvaluator() {
        stack = new StackComposition<Integer>();
    }
    public int evaluatePostFixExpression(StringBuffer expression) {
        expression.append(')');     // Appending the right parenthesis
        int i = 0;
        double result = 0;

        // Go until the closing parenthesis is hit
        while ( expression.charAt(i) != ')' ) {
            // Reset the StringBuilder
            StringBuilder element = new StringBuilder("");
            boolean number = false;
            while ( expression.charAt(i) != ' ' &&  expression.charAt(i) != ')' ) {
                if (Character.isDigit(expression.charAt(i))) {
                    // Append the digit
                    element.append(expression.charAt(i));
                    number = true;  // Signify that it's a number
                } else {
                    // Get the operator
                    element.append(expression.charAt(i));
                }
                // Increment i
                ++i;
            }

            // Once it is evaluated, either push it onto the stack or do the operation
            if (number) {
                // Push the number to the stack
                stack.push(Integer.valueOf(element.toString()));
            } else {
                calculate(stack.pop(), element.toString(), stack.pop());
            }

            // Increment i if not at the end
            if (expression.charAt(i) != ')') {
                ++i;
            }

        }


        return stack.pop();
    }

    public void calculate(int x, String operator, int y) {
        if (operator.equals("+")) {
            stack.push(y + x);
        } else if (operator.equals("-")) {
            stack.push(y - x);
        } else if (operator.equals("*")) {
            stack.push(y * x);
        } else if (operator.equals("/")) {
            stack.push(y / x);
        } else if (operator.equals("^")) {
            stack.push((int) Math.pow(y, x));
        } else if (operator.equals("%")) {
            stack.push(y % x);
        }
    }

}
