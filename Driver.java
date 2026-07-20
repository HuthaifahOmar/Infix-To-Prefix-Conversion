
package com.example.demo2; // data structur 3rd project 
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class Driver extends Application {

    private RadioButton customMode;
    private RadioButton conventionalMode;
    private TextArea inputArea;
    private TextArea outputArea;
    private TextField operandField;
    private TextField operatorField;
    private TextField priorityField;

    private MyDoubleLinkedList<String> operands;
    private MyDoubleLinkedList<OperatorRule> rules;
    private ExpressionResult lastResult;

    private ExpressionValidator validator;
    private ExpressionConverter converter;
    private ExpressionEvaluator evaluator;

    @Override
    public void start(Stage stage) {
        operands = new MyDoubleLinkedList<String>();
        rules = new ExpressionConverter().conventionalRules();
        lastResult = new ExpressionResult();

        validator = new ExpressionValidator();
        converter = new ExpressionConverter();
        evaluator = new ExpressionEvaluator();

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(12));

        root.setTop(buildModeBar());
        root.setCenter(buildMainArea());
        root.setRight(buildCustomEditor());
        root.setBottom(buildButtonBar(stage));

        Scene scene = new Scene(root, 900, 560);
        stage.setTitle("Notation Conversion System");
        stage.setScene(scene);
        stage.show();
    }

    private HBox buildModeBar() {
        ToggleGroup group = new ToggleGroup();

        customMode = new RadioButton("Custom Notation");
        conventionalMode = new RadioButton("Conventional Notation");
        customMode.setToggleGroup(group);
        conventionalMode.setToggleGroup(group);
        conventionalMode.setSelected(true);

        HBox box = new HBox(12, new Label("Mode:"), conventionalMode, customMode);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(0, 0, 12, 0));
        return box;
    }

    private VBox buildMainArea() {
        inputArea = new TextArea();
        inputArea.setPromptText("Enter tokens separated by spaces, for example: 3 + 4 * 2");
        inputArea.setPrefRowCount(8);

        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefRowCount(14);

        VBox box = new VBox(8,
                new Label("Expression"),
                inputArea,
                new Label("Result"),
                outputArea);
        box.setPadding(new Insets(0, 12, 0, 0));
        return box;
    }

    private VBox buildCustomEditor() {
        operandField = new TextField();
        operandField.setPromptText("Operand");

        operatorField = new TextField();
        operatorField.setPromptText("Operator");

        priorityField = new TextField();
        priorityField.setPromptText("Priority");

        Button addOperand = new Button("Add Operand");
        addOperand.setMaxWidth(Double.MAX_VALUE);
        addOperand.setOnAction(e -> addOperand());

        Button removeOperand = new Button("Remove Operand");
        removeOperand.setMaxWidth(Double.MAX_VALUE);
        removeOperand.setOnAction(e -> removeOperand());

        Button addOrUpdateRule = new Button("Add/Modify Rule");
        addOrUpdateRule.setMaxWidth(Double.MAX_VALUE);
        addOrUpdateRule.setOnAction(e -> addOrModifyRule());

        Button removeRule = new Button("Remove Rule");
        removeRule.setMaxWidth(Double.MAX_VALUE);
        removeRule.setOnAction(e -> removeRule());

        VBox box = new VBox(8,
                new Label("Custom operands/rules"),
                operandField,
                addOperand,
                removeOperand,
                operatorField,
                priorityField,
                addOrUpdateRule,
                removeRule);
        box.setPrefWidth(210);
        return box;
    }

    private HBox buildButtonBar(Stage stage) {
        Button loadExpression = new Button("Read File");
        loadExpression.setOnAction(e -> readExpressionFile(stage));

        Button loadOperands = new Button("Load Operands");
        loadOperands.setOnAction(e -> readOperandsFile(stage));

        Button loadRules = new Button("Load Rules");
        loadRules.setOnAction(e -> readRulesFile(stage));

        Button infix = new Button("Infix");
        infix.setOnAction(e -> convertFromInfix());

        Button postfix = new Button("Postfix");
        postfix.setOnAction(e -> convertFromPostfix());

        Button prefix = new Button("Prefix");
        prefix.setOnAction(e -> convertFromPrefix());

        Button report = new Button("Generate Report");
        report.setOnAction(e -> generateReport(stage));

        Button clear = new Button("Clear");
        clear.setOnAction(e -> clearAll());

        HBox box = new HBox(8, loadExpression, loadOperands, loadRules,
                infix, postfix, prefix, report, clear);
        box.setPadding(new Insets(12, 0, 0, 0));
        box.setAlignment(Pos.CENTER_LEFT);
        return box;
    }

    private void convertFromInfix() {
        convertInput("infix");
    }

    private void convertFromPostfix() {
        convertInput("postfix");
    }

    private void convertFromPrefix() {
        convertInput("prefix");
    }

    private void convertInput(String notation) {
        String text = inputArea.getText();
        if (text == null || text.trim().length() == 0) {
            lastResult = new ExpressionResult();
            lastResult.setError("Expression is empty.");
            showPopup("Validation Error", "Expression is empty.");
            showResult();
            return;
        }

        Scanner scanner = new Scanner(text);
        String report = "";
        int count = 0;
        int errorCount = 0;
        ExpressionResult singleResult = null;

        while (scanner.hasNextLine()) {
            String expression = scanner.nextLine().trim();
            if (expression.length() == 0) {
                continue;
            }

            ExpressionResult result;
            if ("infix".equals(notation)) {
                result = processInfixExpression(expression);
            } else if ("postfix".equals(notation)) {
                result = processPostfixExpression(expression);
            } else {
                result = processPrefixExpression(expression);
            }

            count++;
            singleResult = result;
            if (result.hasError()) {
                errorCount++;
            }

            report += "Expression " + count + "\n";
            report += result.toReportText();
            report += "\n";
        }
        scanner.close();

        if (count == 0) {
            lastResult = new ExpressionResult();
            lastResult.setError("Expression is empty.");
            showPopup("Validation Error", "Expression is empty.");
            showResult();
            return;
        }

        if (count == 1) {
            lastResult = singleResult;
            showResult();
        } else {
            lastResult = new ExpressionResult();
            lastResult.setOriginal("Multiple expressions");
            if (errorCount > 0) {
                lastResult.setError(errorCount + " expression(s) have errors.");
            }
            outputArea.setText(report.trim());
        }

        if (errorCount > 0) {
            showPopup("Processing Finished", errorCount + " expression(s) have errors. Check the result area.");
        }
    }

    private ExpressionResult processInfixExpression(String expression) {
        boolean custom = customMode.isSelected();
        MyDoubleLinkedList<OperatorRule> activeRules = activeRules();
        String error = validator.validateInfix(expression, custom, operands, activeRules);

        ExpressionResult result = new ExpressionResult();
        result.setOriginal(expression);
        result.setInfix(expression);

        if (error.length() > 0) {
            result.setError(error);
            return result;
        }

        String postfix = converter.infixToPostfix(expression, activeRules);
        String prefix = converter.infixToPrefix(expression, activeRules);

        if (postfix.length() == 0 || prefix.length() == 0) {
            result.setPostfix(postfix);
            result.setPrefix(prefix);
            result.setError("Conversion failed. Check expression format and operator rules.");
            return result;
        }

        result.setPostfix(postfix);
        result.setPrefix(prefix);
        if (!custom) {
            String evaluation = evaluator.evaluatePostfix(result.getPostfix());
            result.setEvaluation(evaluation);
            if (evaluation.startsWith("Error:")) {
                result.setError(evaluation);
            }
        }
        return result;
    }

    private ExpressionResult processPostfixExpression(String expression) {
        boolean custom = customMode.isSelected();
        MyDoubleLinkedList<OperatorRule> activeRules = activeRules();
        String error = validator.validatePostfix(expression, custom, operands, activeRules);

        ExpressionResult result = new ExpressionResult();
        result.setOriginal(expression);
        result.setPostfix(expression);

        if (error.length() > 0) {
            result.setError(error);
            return result;
        }

        String infix = converter.postfixToInfix(expression, activeRules);
        String prefix = converter.postfixToPrefix(expression, activeRules);

        if (infix.length() == 0 || prefix.length() == 0) {
            result.setInfix(infix);
            result.setPrefix(prefix);
            result.setError("Conversion failed. Check expression format and operator rules.");
            return result;
        }

        result.setInfix(infix);
        result.setPrefix(prefix);
        if (!custom) {
            String evaluation = evaluator.evaluatePostfix(expression);
            result.setEvaluation(evaluation);
            if (evaluation.startsWith("Error:")) {
                result.setError(evaluation);
            }
        }
        return result;
    }

    private ExpressionResult processPrefixExpression(String expression) {
        boolean custom = customMode.isSelected();
        MyDoubleLinkedList<OperatorRule> activeRules = activeRules();
        String error = validator.validatePrefix(expression, custom, operands, activeRules);

        ExpressionResult result = new ExpressionResult();
        result.setOriginal(expression);
        result.setPrefix(expression);

        if (error.length() > 0) {
            result.setError(error);
            return result;
        }

        String infix = converter.prefixToInfix(expression, activeRules);
        String postfix = converter.prefixToPostfix(expression, activeRules);

        if (infix.length() == 0 || postfix.length() == 0) {
            result.setInfix(infix);
            result.setPostfix(postfix);
            result.setError("Conversion failed. Check expression format and operator rules.");
            return result;
        }

        result.setInfix(infix);
        result.setPostfix(postfix);
        if (!custom) {
            String evaluation = evaluator.evaluatePostfix(result.getPostfix());
            result.setEvaluation(evaluation);
            if (evaluation.startsWith("Error:")) {
                result.setError(evaluation);
            }
        }
        return result;
    }

    private MyDoubleLinkedList<OperatorRule> activeRules() {
        if (customMode.isSelected()) {
            return rules;
        }
        return converter.conventionalRules();
    }

    private void showResult() {
        outputArea.setText(lastResult.toReportText());
    }

    private void showPopup(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void readExpressionFile(Stage stage) {
        File file = chooseOpenFile(stage);
        if (file == null) {
            return;
        }
        try {
            inputArea.setText(readWholeFile(file));
        } catch (FileNotFoundException ex) {
            outputArea.setText("Error: file not found.");
            showPopup("File Error", "File not found.");
        }
    }

    private void readOperandsFile(Stage stage) {
        File file = chooseOpenFile(stage);
        if (file == null) {
            return;
        }
        try {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNext()) {
                operands.addUsersorted(scanner.next());
            }
            scanner.close();
            outputArea.setText("Operands loaded.");
        } catch (FileNotFoundException ex) {
            outputArea.setText("Error: operands file not found.");
            showPopup("File Error", "Operands file not found.");
        }
    }

    private void readRulesFile(Stage stage) {
        File file = chooseOpenFile(stage);
        if (file == null) {
            return;
        }
        try {
            Scanner scanner = new Scanner(file);
            rules.clear();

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
                        String operator = current.getData();
                        rules.delete(new OperatorRule(operator, priority));
                        rules.addUsersorted(new OperatorRule(operator, priority));
                        current = current.getNext();
                    }
                }
            }
            scanner.close();
            outputArea.setText("Rules loaded.");
        } catch (FileNotFoundException ex) {
            outputArea.setText("Error: rules file not found.");
            showPopup("File Error", "Rules file not found.");
        }
    }

    private String readWholeFile(File file) throws FileNotFoundException {
        Scanner scanner = new Scanner(file);
        String text = "";
        while (scanner.hasNextLine()) {
            text += scanner.nextLine() + "\n";
        }
        scanner.close();
        return text.trim();
    }

    private File chooseOpenFile(Stage stage) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose File");
        return chooser.showOpenDialog(stage);
    }

    private void generateReport(Stage stage) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Save Report");
        chooser.setInitialFileName("report.txt");
        File file = chooser.showSaveDialog(stage);
        if (file == null) {
            return;
        }
        try {
            FileWriter writer = new FileWriter(file);
            writer.write(outputArea.getText());
            writer.close();
            outputArea.appendText("\nReport saved.");
        } catch (IOException ex) {
            outputArea.appendText("\nError: could not save report.");
            showPopup("Report Error", "Could not save report.");
        }
    }

    private void addOperand() {
        String value = operandField.getText();
        if (value == null || value.trim().length() == 0) {
            outputArea.setText("Enter operand first.");
            showPopup("Input Error", "Enter operand first.");
            return;
        }
        operands.addUsersorted(value.trim());
        outputArea.setText("Operand added: " + value.trim());
    }

    private void removeOperand() {
        String value = operandField.getText();
        if (value == null || value.trim().length() == 0) {
            outputArea.setText("Enter operand first.");
            showPopup("Input Error", "Enter operand first.");
            return;
        }
        if (operands.delete(value.trim())) {
            outputArea.setText("Operand removed: " + value.trim());
        } else {
            outputArea.setText("Operand not found.");
            showPopup("Input Error", "Operand not found.");
        }
    }

    private void addOrModifyRule() {
        String operator = operatorField.getText();
        String priorityText = priorityField.getText();
        if (operator == null || operator.trim().length() == 0) {
            outputArea.setText("Enter operator first.");
            showPopup("Input Error", "Enter operator first.");
            return;
        }
        try {
            int priority = Integer.parseInt(priorityText.trim());
            rules.delete(new OperatorRule(operator.trim(), priority));
            rules.addUsersorted(new OperatorRule(operator.trim(), priority));
            outputArea.setText("Rule saved: " + operator.trim() + " " + priority);
        } catch (Exception ex) {
            outputArea.setText("Priority must be an integer.");
            showPopup("Input Error", "Priority must be an integer.");
        }
    }

    private void removeRule() {
        String operator = operatorField.getText();
        if (operator == null || operator.trim().length() == 0) {
            outputArea.setText("Enter operator first.");
            showPopup("Input Error", "Enter operator first.");
            return;
        }
        if (rules.delete(new OperatorRule(operator.trim(), 0))) {
            outputArea.setText("Rule removed.");
        } else {
            outputArea.setText("Rule not found.");
            showPopup("Input Error", "Rule not found.");
        }
    }

    private void clearAll() {
        inputArea.clear();
        outputArea.clear();
        operandField.clear();
        operatorField.clear();
        priorityField.clear();
        lastResult = new ExpressionResult();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
