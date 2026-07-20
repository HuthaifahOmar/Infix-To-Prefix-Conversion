package com.example.demo2;
public class ExpressionValidator {

    public String validateInfix(String expression, boolean customMode,
                                MyDoubleLinkedList<String> operands, MyDoubleLinkedList<OperatorRule> rules) {
        if (isEmpty(expression)) {
            return "Expression is empty.";
        }
        if (!parenthesesBalanced(expression)) {
            return "Mismatched parentheses.";
        }

        boolean expectOperand = true;
        ScannerBySpace scanner = new ScannerBySpace(expression);

        while (scanner.hasNext()) {
            String token = scanner.next();

            if ("(".equals(token)) {
                if (!expectOperand) {
                    return "Missing operator before '('.";
                }
                expectOperand = true;
            } else if (")".equals(token)) {
                if (expectOperand) {
                    return "Missing operand before ')'.";
                }
                expectOperand = false;
            } else if (isOperator(token, customMode, rules)) {
                if (expectOperand) {
                    return "Missing operand before operator '" + token + "'.";
                }
                expectOperand = true;
            } else if (isOperand(token, customMode, operands)) {
                if (!expectOperand) {
                    return "Missing operator before operand '" + token + "'.";
                }
                expectOperand = false;
            } else {
                return invalidTokenMessage(token, customMode);
            }
        }

        if (expectOperand) {
            return "Expression cannot end with an operator.";
        }

        return "";
    }

    public String validatePostfix(String expression, boolean customMode,
                                  MyDoubleLinkedList<String> operands, MyDoubleLinkedList<OperatorRule> rules) {
        if (isEmpty(expression)) {
            return "Expression is empty.";
        }

        Stack<String> stack = new Stack<String>();
        ScannerBySpace scanner = new ScannerBySpace(expression);

        while (scanner.hasNext()) {
            String token = scanner.next();

            if ("(".equals(token) || ")".equals(token)) {
                return "Parentheses are not valid in postfix expression.";
            } else if (isOperand(token, customMode, operands)) {
                stack.push("value");
            } else if (isOperator(token, customMode, rules)) {
                if (stack.isEmpty()) {
                    return "Missing operand before operator '" + token + "'.";
                }
                stack.pop();

                if (stack.isEmpty()) {
                    return "Missing operand before operator '" + token + "'.";
                }
                stack.pop();

                stack.push("value");
            } else {
                return invalidTokenMessage(token, customMode);
            }
        }

        if (stack.isEmpty()) {
            return "Expression is empty.";
        }

        stack.pop();
        if (!stack.isEmpty()) {
            return "Too many operands in postfix expression.";
        }

        return "";
    }

    public String validatePrefix(String expression, boolean customMode,
                                 MyDoubleLinkedList<String> operands, MyDoubleLinkedList<OperatorRule> rules) {
        if (isEmpty(expression)) {
            return "Expression is empty.";
        }

        Stack<String> tokenStack = new Stack<String>();
        Stack<String> expressionStack = new Stack<String>();
        ScannerBySpace scanner = new ScannerBySpace(expression);

        while (scanner.hasNext()) {
            tokenStack.push(scanner.next());
        }

        while (!tokenStack.isEmpty()) {
            String token = tokenStack.pop();

            if ("(".equals(token) || ")".equals(token)) {
                return "Parentheses are not valid in prefix expression.";
            } else if (isOperand(token, customMode, operands)) {
                expressionStack.push("value");
            } else if (isOperator(token, customMode, rules)) {
                if (expressionStack.isEmpty()) {
                    return "Missing operand after operator '" + token + "'.";
                }
                expressionStack.pop();

                if (expressionStack.isEmpty()) {
                    return "Missing operand after operator '" + token + "'.";
                }
                expressionStack.pop();

                expressionStack.push("value");
            } else {
                return invalidTokenMessage(token, customMode);
            }
        }

        if (expressionStack.isEmpty()) {
            return "Expression is empty.";
        }

        expressionStack.pop();
        if (!expressionStack.isEmpty()) {
            return "Too many operands in prefix expression.";
        }

        return "";
    }

    public boolean isConventionalOperator(String token) {
        return "+".equals(token) || "-".equals(token) || "*".equals(token)
                || "/".equals(token) || "^".equals(token);
    }

    public boolean isNumeric(String token) {
        if (isEmpty(token)) {
            return false;
        }
        try {
            Double.parseDouble(token);
            return true;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    public boolean parenthesesBalanced(String expression) {
        Stack<String> stack = new Stack<String>();
        ScannerBySpace scanner = new ScannerBySpace(expression);
        while (scanner.hasNext()) {
            String token = scanner.next();
            if ("(".equals(token)) {
                stack.push(token);
            } else if (")".equals(token)) {
                if (stack.isEmpty()) {
                    return false;
                }
                stack.pop();
            }
        }
        return stack.isEmpty();
    }

    private boolean isEmpty(String text) {
        return text == null || text.trim().length() == 0;
    }

    private boolean isOperator(String token, boolean customMode,
                               MyDoubleLinkedList<OperatorRule> rules) {
        if (customMode) {
            return containsOperator(token, rules);
        }
        return isConventionalOperator(token);
    }

    private boolean isOperand(String token, boolean customMode,
                              MyDoubleLinkedList<String> operands) {
        if (customMode) {
            return operands != null && operands.exists(token);
        }
        return isNumeric(token);
    }

    private boolean containsOperator(String token, MyDoubleLinkedList<OperatorRule> rules) {
        if (rules == null || token == null) {
            return false;
        }

        MyDNode<OperatorRule> current = rules.getDummy().getNext();
        while (current != rules.getDummy()) {
            OperatorRule rule = current.getData();
            if (rule != null && token.equals(rule.getOperator())) {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    private String invalidTokenMessage(String token, boolean customMode) {
        if (customMode) {
            return "Invalid token '" + token + "'. It is not in operands or operator rules.";
        }
        return "Invalid token '" + token + "'. Conventional mode accepts numbers and + - * / ^ only.";
    }
}
