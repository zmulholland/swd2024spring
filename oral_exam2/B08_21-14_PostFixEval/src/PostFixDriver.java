/**
 *
 *
 * @author Zack Mulholland
 */

import java.util.Scanner;

public class PostFixDriver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);   // The scanner for input
        System.out.print("Enter your PostFix expression: ");
        // Get the expression
        StringBuffer expression = new StringBuffer(scanner.nextLine());

        PostFixEvaluator evaluator = new PostFixEvaluator();

        System.out.printf("The result is %d%n", evaluator.evaluatePostFixExpression(expression));

    }
}
