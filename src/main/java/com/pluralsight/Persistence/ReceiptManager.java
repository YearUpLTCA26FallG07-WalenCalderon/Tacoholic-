package com.pluralsight.Persistence;

import java.io.File;
import java.time.format.DateTimeFormatter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class ReceiptManager {
    private String receiptFolder;
    private DateTimeFormatter dateFormat;

    public ReceiptManager(String receiptFolder) {
        this.receiptFolder = receiptFolder;
        dateFormat = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    }


    public String readReceipt(String filePath) throws IOException {
        StringBuilder text = new StringBuilder();

        try (FileReader reader = new FileReader(filePath, StandardCharsets.UTF_8)) {
            int character = reader.read();

            while (character != -1) {
                text.append((char) character);
                character = reader.read();
            }
        }

        return text.toString();
    }

    public String saveReceipt(Receipt receipt) throws IOException {
        File folder = new File(receiptFolder);
        folder.mkdirs(); // Making Directory

        if (!folder.isDirectory()) {
            throw new IOException("Could not create the receipts folder.");
        }

        String fileName = receipt.getPlacedAt().format(dateFormat) + ".txt";
        File file = new File(folder, fileName);
        String contents = receipt.format();

        if (!file.createNewFile()) {
            throw new IOException("Receipt already exists: " + fileName);
        }

        try (FileWriter writer = new FileWriter(file, StandardCharsets.UTF_8)) {
            writer.write(contents);
        } catch (IOException exception) {
            if (!file.delete()) {
                exception.addSuppressed(new IOException("Could not remove the incomplete receipt: " + file));
            }
            throw exception;
        }

        return file.getPath();
    }
}
