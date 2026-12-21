package com.yatrax.receipt;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public abstract class Receipt {
    protected static final String RECEIPT_DIR = "tickets";
    protected static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss");

    // Template Method
    public final String generateAndSave() {
        String content = buildHeader() + "\n" + buildBody() + "\n" + buildFooter();
        saveToFile(getFileName(), content);
        return content;
    }

    protected abstract String getFileName();
    protected abstract String buildHeader();
    protected abstract String buildBody();

    protected String buildFooter() {
        return """
                ------------------------------------------------------------
                Thank you for travelling with Yatra-X Railways!
                This is a computer-generated e-receipt. No signature needed.
                ============================================================
                """;
    }

    private void saveToFile(String fileName, String content) {
        File dir = new File(RECEIPT_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File file = new File(dir, fileName);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(content);
        } catch (IOException e) {
            System.err.println("[Receipt Warning] Failed to save receipt: " + e.getMessage());
        }
    }

    public String getSavedPath() {
        return RECEIPT_DIR + File.separator + getFileName();
    }
}
