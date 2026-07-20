package com.example.demo2;
public class ScannerBySpace {

    private String text;
    private int index;

    public ScannerBySpace(String text) {
        if (text == null) {
            this.text = "";
        } else {
            this.text = text;
        }
        index = 0;
    }

    public boolean hasNext() {
        skipSpaces();
        return index < text.length();
    }

    public String next() {
        skipSpaces();

        if (index >= text.length()) {
            return "";
        }

        char current = text.charAt(index);
        if (isSingleTokenChar(current)) {
            index++;
            return String.valueOf(current);
        }

        String token = "";
        while (index < text.length()
                && !Character.isWhitespace(text.charAt(index))
                && !isSingleTokenChar(text.charAt(index))) {
            token += text.charAt(index);
            index++;
        }
        return token;
    }

    private void skipSpaces() {
        while (index < text.length() && Character.isWhitespace(text.charAt(index))) {
            index++;
        }
    }

    private boolean isSingleTokenChar(char ch) {
        return ch == '(' || ch == ')' || ch == '+'
                || ch == '-' || ch == '*' || ch == '/'
                || ch == '^' || ch == '$';
    }
}
