package com.epam.campus;

import java.io.*;

public class AdvancedFileReaderService implements FileReaderService {

    private final FileReaderConfig config;

    public AdvancedFileReaderService(FileReaderConfig config) {
        this.config = config;
    }

    @Override
    public void readFile(String filePath) throws FileReadingException {

        validateFilePath(filePath);
        File file = new File(filePath);
        validateFile(file);

        BufferedReader reader = null;

        try {
            reader = new BufferedReader(
                    new InputStreamReader(
                            new FileInputStream(file),
                            config.getEncoding()
                    )
            );

            System.out.println("\n--- File Content (" + config.getEncoding() + ") ---");

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (FileNotFoundException e) {
            throw new FileReadingException(
                    "File not found: The file at '" + filePath + "' does not exist or cannot be accessed.",
                    e
            );

        } catch (IOException e) {
            throw new FileReadingException(
                    "I/O Error: There was an issue reading the file '" + file.getName() + "'.",
                    e
            );

        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.out.println("Warning: Failed to close file stream safely.");
                }
            }
        }
    }

    private void validateFilePath(String path) throws FileReadingException {
        if (path == null || path.trim().isEmpty()) {
            throw new FileReadingException("Invalid Path: File path must not be empty.", null);
        }
        if (path.contains("..")) {
            throw new FileReadingException("Security Error: Directory traversal ('..') is not allowed.", null);
        }
    }

    private void validateFile(File file) throws FileReadingException {
        if (!file.exists()) {
            throw new FileReadingException("The specified file does not exist.", null);
        }
        if (!file.canRead()) {
            throw new FileReadingException("Permission Denied: Unable to read the file.", null);
        }
        if (file.length() > config.getMaxFileSize()) {
            throw new FileReadingException(
                    "File Too Large: Maximum allowed size is "
                            + (config.getMaxFileSize() / (1024 * 1024)) +
                            "MB.",
                    null
            );
        }
    }
}
