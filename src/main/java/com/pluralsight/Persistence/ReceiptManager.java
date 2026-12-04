package com.pluralsight.Persistence;

import java.io.*;
import java.time.format.DateTimeFormatter;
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

    public String saveReceipt(Receipt receipt) {
        File folder = new File(receiptFolder);
        folder.mkdirs(); // Making Directory

        if (!folder.isDirectory()) {
            try {
                throw new IOException("Could not create the receipts folder.");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        String fileName = receipt.getPlacedAt().format(dateFormat) + ".txt";
        File file = new File(folder, fileName);
        String contents = receipt.format();

        try {
            if (!file.createNewFile()) {
                try {
                    throw new IOException("Receipt already exists: " + fileName);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try {
            FileWriter writer = new FileWriter(file, StandardCharsets.UTF_8);
            writer.write(contents);
            writer.close();
        } catch (IOException exception) {
            if (!file.delete()) {
                exception.addSuppressed(new IOException("Could not remove the incomplete receipt: " + file));
            }

            try {
                throw exception;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }

        return file.getPath();
    }
}
