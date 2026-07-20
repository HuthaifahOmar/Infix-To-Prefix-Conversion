package com.example.demo2;
public class ExpressionConverter {

    public String infixToPostfix(String expression, MyDoubleLinkedList<OperatorRule> rules) {
        if (expression == null || expression.trim().length() == 0) {
            return "";
        }

        String result = "";
        Stack<String> stack = new Stack<String>();
        ScannerBySpace scanner = new ScannerBySpace(expression);

        while (scanner.hasNext()) {
            String token = scanner.next();

            if ("(".equals(token)) {
                stack.push(token);
            } else if (")".equals(token)) {
                boolean foundOpenParenthesis = false;

                while (!stack.isEmpty()) {
                    String top = stack.pop();
                    if ("(".equals(top)) {
                        foundOpenParenthesis = true;
                        break;
                    }
                    result += top + " ";
                }

                if (!foundOpenParenthesis) {
                    return "";
                }
            } else if (priorityOf(token, rules) != -1) {
                while (!stack.isEmpty()
                        && !"(".equals(stack.peek())
                        && priorityOf(stack.peek(), rules) >= priorityOf(token, rules)) {
                    result += stack.pop() + " ";
                }
                stack.push(token);
            } else {
                result += token + " ";
            }
        }

        while (!stack.isEmpty()) {
            String top = stack.pop();
            if ("(".equals(top) || ")".equals(top)) {
                return "";
            }
            result += top + " ";
        }

        return result.trim();
    }

    public String infixToPrefix(String expression, MyDoubleLinkedList<OperatorRule> rules) {
        if (expression == null || expression.trim().length() == 0) {
            return "";
        }

        Stack<String> tokenStack = new Stack<String>();
        ScannerBySpace scanner = new ScannerBySpace(expression);

        while (scanner.hasNext()) {
            tokenStack.push(scanner.next());
        }

        String reversedInfix = "";
        while (!tokenStack.isEmpty()) {
            String token = tokenStack.pop();
            if ("(".equals(token)) {
                reversedInfix += ") ";
            } else if (")".equals(token)) {
                reversedInfix += "( ";
            } else {
                reversedInfix += token + " ";
            }
        }

        String reversedPostfix = infixToPostfixForPrefix(reversedInfix.trim(), rules);
        if (reversedPostfix.length() == 0) {
            return "";
        }

        ScannerBySpace postfixScanner = new ScannerBySpace(reversedPostfix);
        while (postfixScanner.hasNext()) {
            tokenStack.push(postfixScanner.next());
        }

        String prefix = "";
        while (!tokenStack.isEmpty()) {
            prefix += tokenStack.pop() + " ";
        }

        return prefix.trim();
    }

    private String infixToPostfixForPrefix(String expression, MyDoubleLinkedList<OperatorRule> rules) {
        String result = "";
        Stack<String> stack = new Stack<String>();
        ScannerBySpace scanner = new ScannerBySpace(expression);

        while (scanner.hasNext()) {
            String token = scanner.next();

            if ("(".equals(token)) {
                stack.push(token);
            } else if (")".equals(token)) {
                boolean foundOpenParenthesis = false;

                while (!stack.isEmpty()) {
                    String top = stack.pop();
                    if ("(".equals(top)) {
                        foundOpenParenthesis = true;
                        break;
                    }
                    result += top + " ";
                }

                if (!foundOpenParenthesis) {
                    return "";
                }
            } else if (priorityOf(token, rules) != -1) {
                while (!stack.isEmpty()
                        && !"(".equals(stack.peek())
                        && priorityOf(stack.peek(), rules) > priorityOf(token, rules)) {
                    result += stack.pop() + " ";
                }
                stack.push(token);
            } else {
                result += token + " ";
            }
        }

        while (!stack.isEmpty()) {
            String top = stack.pop();
            if ("(".equals(top) || ")".equals(top)) {
                return "";
            }
            result += top + " ";
        }

        return result.trim();
    }

    public String postfixToInfix(String expression) {
        return postfixToInfix(expression, conventionalRules());
    }

    public String postfixToInfix(String expression, MyDoubleLinkedList<OperatorRule> rules) {
        if (expression == null || expression.trim().length() == 0) {
            return "";
        }

        Stack<String> stack = new Stack<String>();
        ScannerBySpace scanner = new ScannerBySpace(expression);

        while (scanner.hasNext()) {
            String token = scanner.next();

            if (priorityOf(token, rules) != -1) {
                if (stack.isEmpty()) {
                    return "";
                }
                String right = stack.pop();

                if (stack.isEmpty()) {
                    return "";
                }
                String left = stack.pop();

                stack.push("( " + left + " " + token + " " + right + " )");
            } else {
                stack.push(token);
            }
        }

        if (stack.isEmpty()) {
            return "";
        }

        String result = stack.pop();
        if (!stack.isEmpty()) {
            return "";
        }

        return result;
    }

    public String prefixToInfix(String expression) {
        return prefixToInfix(expression, conventionalRules());
    }

    public String prefixToInfix(String expression, MyDoubleLinkedList<OperatorRule> rules) {
        if (expression == null || expression.trim().length() == 0) {
            return "";
        }

        Stack<String> tokenStack = new Stack<String>();
        Stack<String> expressionStack = new Stack<String>();
        ScannerBySpace scanner = new ScannerBySpace(expression);

        while (scanner.hasNext()) {
            tokenStack.push(scanner.next());
        }

        while (!tokenStack.isEmpty()) {
            String token = tokenStack.pop();

            if (priorityOf(token, rules) != -1) {
                if (expressionStack.isEmpty()) {
                    return "";
                }
                String left = expressionStack.pop();

                if (expressionStack.isEmpty()) {
                    return "";
                }
                String right = expressionStack.pop();

                expressionStack.push("( " + left + " " + token + " " + right + " )");
            } else {
                expressionStack.push(token);
            }
        }

        if (expressionStack.isEmpty()) {
            return "";
        }

        String result = expressionStack.pop();
        if (!expressionStack.isEmpty()) {
            return "";
        }

        return result;
    }

    public String postfixToPrefix(String expression) {
        return postfixToPrefix(expression, conventionalRules());
    }

    public String postfixToPrefix(String expression, MyDoubleLinkedList<OperatorRule> rules) {
        if (expression == null || expression.trim().length() == 0) {
            return "";
        }

        Stack<String> stack = new Stack<String>();
        ScannerBySpace scanner = new ScannerBySpace(expression);

        while (scanner.hasNext()) {
            String token = scanner.next();

            if (priorityOf(token, rules) != -1) {
                if (stack.isEmpty()) {
                    return "";
                }
                String right = stack.pop();

                if (stack.isEmpty()) {
                    return "";
                }
                String left = stack.pop();

                stack.push(token + " " + left + " " + right);
            } else {
                stack.push(token);
            }
        }

        if (stack.isEmpty()) {
            return "";
        }

        String result = stack.pop();
        if (!stack.isEmpty()) {
            return "";
        }

        return result;
    }

    public String prefixToPostfix(String expression) {
        return prefixToPostfix(expression, conventionalRules());
    }

    public String prefixToPostfix(String expression, MyDoubleLinkedList<OperatorRule> rules) {
        if (expression == null || expression.trim().length() == 0) {
            return "";
        }

        Stack<String> tokenStack = new Stack<String>();
        Stack<String> expressionStack = new Stack<String>();
        ScannerBySpace scanner = new ScannerBySpace(expression);

        while (scanner.hasNext()) {
            tokenStack.push(scanner.next());
        }

        while (!tokenStack.isEmpty()) {
            String token = tokenStack.pop();

            if (priorityOf(token, rules) != -1) {
                if (expressionStack.isEmpty()) {
                    return "";
                }
                String left = expressionStack.pop();

                if (expressionStack.isEmpty()) {
                    return "";
                }
                String right = expressionStack.pop();

                expressionStack.push(left + " " + right + " " + token);
            } else {
                expressionStack.push(token);
            }
        }

        if (expressionStack.isEmpty()) {
            return "";
        }

        String result = expressionStack.pop();
        if (!expressionStack.isEmpty()) {
            return "";
        }

        return result;
    }

    public int priorityOf(String operator, MyDoubleLinkedList<OperatorRule> rules) {
        MyDNode<OperatorRule> current = rules.getDummy().getNext();
        while (current != rules.getDummy()) {
            OperatorRule rule = current.getData();
            if (rule != null && operator.equals(rule.getOperator())) {
                return rule.getPriority();
            }
            current = current.getNext();
        }
        return -1;
    }

    public MyDoubleLinkedList<OperatorRule> conventionalRules() {
        MyDoubleLinkedList<OperatorRule> rules = new MyDoubleLinkedList<OperatorRule>();
        rules.addUsersorted(new OperatorRule("+", 1));
        rules.addUsersorted(new OperatorRule("-", 1));
        rules.addUsersorted(new OperatorRule("*", 2));
        rules.addUsersorted(new OperatorRule("/", 2));
        rules.addUsersorted(new OperatorRule("^", 3));
        return rules;
    }
}
