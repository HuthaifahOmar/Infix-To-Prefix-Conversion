package com.example.demo2;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ProjectFileTester {

    public static void main(String[] args) throws FileNotFoundException {
        MyDoubleLinkedList<String> operands = loadOperands("language_domain.txt");
        MyDoubleLinkedList<OperatorRule> rules = loadRules("precedence_rules.txt");

        testFile("conventional_expressions.txt", false, operands, new ExpressionConverter().conventionalRules());
        testFile("stress_test_B.txt", false, operands, new ExpressionConverter().conventionalRules());
        testFile("custom_expressions.txt", true, operands, rules);
        testFile("stress_test_A.txt", true, operands, rules);
    }

    private static void testFile(String fileName, boolean customMode,
                                 MyDoubleLinkedList<String> operands, MyDoubleLinkedList<OperatorRule> rules)
            throws FileNotFoundException {
        ExpressionValidator validator = new ExpressionValidator();
        ExpressionConverter converter = new ExpressionConverter();
        ExpressionEvaluator evaluator = new ExpressionEvaluator();

        Scanner scanner = new Scanner(new File(fileName));
        int total = 0;
        int valid = 0;
        int invalid = 0;

        System.out.println("FILE: " + fileName);
        while (scanner.hasNextLine()) {
            String expression = scanner.nextLine().trim();
            if (expression.length() == 0) {
                continue;
            }

            total++;
            String error = validator.validateInfix(expression, customMode, operands, rules);
            if (error.length() > 0) {
                invalid++;
                System.out.println("  INVALID: " + expression + " -> " + error);
            } else {
                valid++;
                String postfix = converter.infixToPostfix(expression, rules);
                String prefix = converter.infixToPrefix(expression, rules);
                String evaluation = "";
                if (!customMode) {
                    evaluation = evaluator.evaluatePostfix(postfix);
                }
                System.out.println("  VALID: " + expression);
                System.out.println("    Postfix: " + postfix);
                System.out.println("    Prefix: " + prefix);
                if (!customMode) {
                    System.out.println("    Evaluation: " + evaluation);
                }
            }
        }
        scanner.close();

        System.out.println("  Summary: total=" + total + ", valid=" + valid + ", invalid=" + invalid);
        System.out.println();
    }

    private static MyDoubleLinkedList<String> loadOperands(String fileName) throws FileNotFoundException {
        MyDoubleLinkedList<String> operands = new MyDoubleLinkedList<String>();
        Scanner scanner = new Scanner(new File(fileName));
        while (scanner.hasNext()) {
            operands.addUsersorted(scanner.next());
        }
        scanner.close();
        return operands;
    }

    private static MyDoubleLinkedList<OperatorRule> loadRules(String fileName) throws FileNotFoundException {
        MyDoubleLinkedList<OperatorRule> rules = new MyDoubleLinkedList<OperatorRule>();
        Scanner scanner = new Scanner(new File(fileName));
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            Scanner lineScanner = new Scanner(line);
            MyDoubleLinkedList<String> lineOperators = new MyDoubleLinkedList<String>();
            int priority = -1;

            while (lineScanner.hasNext()) {
                if (lineScanner.hasNextInt()) {
                    priority = lineScanner.nextInt();
                } else {
                    lineOperators.addLast(lineScanner.next());
                }
            }
            lineScanner.close();

            if (priority != -1) {
                MyDNode<String> current = lineOperators.getDummy().getNext();
                while (current != lineOperators.getDummy()) {
                    rules.addUsersorted(new OperatorRule(current.getData(), priority));
                    current = current.getNext();
                }
            }
        }
        scanner.close();
        return rules;
    }
}
