package com.example.demo2;
public class OperatorRule implements Comparable<OperatorRule> {

    private String operator;
    private int priority;

    public OperatorRule(String operator, int priority) {
        this.operator = operator;
        this.priority = priority;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    @Override
    public int compareTo(OperatorRule other) {
        if (other == null || other.operator == null) {
            return 1;
        }
        if (operator == null) {
            return -1;
        }
        return operator.compareTo(other.operator);
    }

    @Override
    public String toString() {
        return operator + " " + priority;
    }
}
