package com.example.demo2;
public class ExpressionEvaluator {

    public String evaluatePostfix(String expression) {
        if (expression == null || expression.trim().length() == 0) {
            return "Error: expression is empty.";
        }

        Stack<Double> stack = new Stack<Double>();
        ScannerBySpace scanner = new ScannerBySpace(expression);

        while (scanner.hasNext()) {
            String token = scanner.next();

            if (isOperator(token)) {
                if (stack.isEmpty()) {
                    return "Error: missing operand.";
                }
                double right = stack.pop();

                if (stack.isEmpty()) {
                    return "Error: missing operand.";
                }
                double left = stack.pop();

                if ("/".equals(token) && right == 0) {
                    return "Error: division by zero.";
                }

                stack.push(calculate(left, right, token));
            } else {
                try {
                    stack.push(Double.parseDouble(token));
                } catch (NumberFormatException ex) {
                    return "Error: invalid numeric value (" + token + ").";
                }
            }
        }

        if (stack.isEmpty()) {
            return "Error: expression is empty.";
        }

        double result = stack.pop();
        if (!stack.isEmpty()) {
            return "Error: too many operands.";
        }

        return formatNumber(result);
    }

    private boolean isOperator(String token) {
        return "+".equals(token) || "-".equals(token) || "*".equals(token)
                || "/".equals(token) || "^".equals(token);
    }

    private double calculate(double left, double right, String operator) {
        if ("+".equals(operator)) {
            return left + right;
        }
        if ("-".equals(operator)) {
            return left - right;
        }
        if ("*".equals(operator)) {
            return left * right;
        }
        if ("/".equals(operator)) {
            return left / right;
        }
        return Math.pow(left, right);
    }

    private String formatNumber(double number) {
        if (number == (long) number) {
            return String.valueOf((long) number);
        }
        return String.valueOf(number);
    }
}
