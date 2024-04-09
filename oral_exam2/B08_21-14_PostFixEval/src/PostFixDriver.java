/**
 * Driver class for PostFixEvaluator.
 *
 * @author Zack Mulholland
 */

import java.util.Scanner;

public class PostFixDriver {
    /**
     * Main method. Gets the user's postfix expression and creates a PostFixEvaluator object to evaluate it.
     * @param args
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);   // The scanner for input
        System.out.print("Enter your PostFix expression: ");
        // Get the expression
        StringBuffer expression = new StringBuffer(scanner.nextLine());

        // Create the PostFixEvaluator
        PostFixEvaluator evaluator = new PostFixEvaluator();

        // Evaluate the expression and print the result to the screen
        System.out.printf("The result is %d%n", evaluator.evaluatePostFixExpression(expression));
    }
}
