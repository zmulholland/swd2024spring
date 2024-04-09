/**
 * Contains a default constructor and one public method. One private method
 *
 * @author Zack Mulholland
 */

import datastructures.StackComposition;

public class PostFixEvaluator {
    /**
     * The stack the program will use to calculate the expression
     */
    private final StackComposition<Integer> stack;

    /**
     * No-argument constructor. Initializes the stack to be a stack of integers.
     */
    public PostFixEvaluator() {
        stack = new StackComposition<Integer>();
    }

    /**
     * Takes a StringBuffer as an input, which is the PostFix expression. Appends a ")" to the end of it and goes
     * through the expression until that character is found. If the character is a number it appends that number,
     * and if the character is an operator it performs that operation.
     * @param expression The PostFix expression.
     * @return The result of the expression
     */
    public int evaluatePostFixExpression(StringBuffer expression) {
        expression.append(')');     // Appending the right parenthesis
        int i = 0;                  // Indexing variable that goes through the expression

        // Go until the closing parenthesis is hit
        while ( expression.charAt(i) != ')' ) {
            // Reset the StringBuilder to be empty
            StringBuilder element = new StringBuilder("");
            boolean number = false;         // Assume the next thing is an operator and not a number
            while ( expression.charAt(i) != ' ' &&  expression.charAt(i) != ')' ) {
                // While we haven't hit a space or the end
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
                // If it was an operator, call the calculate method with that operator
                calculate(stack.pop(), element.toString(), stack.pop());
            }

            // Increment i if not at the end
            if (expression.charAt(i) != ')') {
                ++i;
            }
        }

        // The final value will be at the top of the stack, so it will be returned
        return stack.pop();
    }

    /**
     * Takes in two integers and an operator and performs that operation. Pushes the result to the stack
     * @param x The first number
     * @param operator The operation to be performed
     * @param y The second number
     */
    private void calculate(int x, String operator, int y) {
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
