package com.example.demo2;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ReportWriter {

    public void writeReport(File file, ExpressionResult result) throws IOException {
        FileWriter writer = new FileWriter(file);
        writer.write(result.toReportText());
        writer.close();
    }
}
