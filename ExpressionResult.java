package com.example.demo2;
public class ExpressionResult {

    private String original;
    private String infix;
    private String postfix;
    private String prefix;
    private String evaluation;
    private String error;

    public String getOriginal() {
        return original;
    }

    public void setOriginal(String original) {
        this.original = original;
    }

    public String getInfix() {
        return infix;
    }

    public void setInfix(String infix) {
        this.infix = infix;
    }

    public String getPostfix() {
        return postfix;
    }

    public void setPostfix(String postfix) {
        this.postfix = postfix;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public String getEvaluation() {
        return evaluation;
    }

    public void setEvaluation(String evaluation) {
        this.evaluation = evaluation;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public boolean hasError() {
        return error != null && error.trim().length() > 0;
    }

    public String toReportText() {
        String text = "";
        text += "Original: " + emptyIfNull(original) + "\n";
        text += "Infix: " + emptyIfNull(infix) + "\n";
        text += "Postfix: " + emptyIfNull(postfix) + "\n";
        text += "Prefix: " + emptyIfNull(prefix) + "\n";
        text += "Evaluation: " + emptyIfNull(evaluation) + "\n";
        text += "Errors: " + emptyIfNull(error) + "\n";
        return text;
    }

    private String emptyIfNull(String value) {
        if (value == null) {
            return "";
        }
        return value;
    }
}

