package com.epam.campus;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderUtility {
    /**
     * Reads content from a file and returns it as a String
     * @param filePath path to the file to be read
     * @return content of the file as String
     * @throws CustomFileNotFoundException if file is not found
     */
    public String readFile(String filePath) throws CustomFileNotFoundException {
        try {
            // Create File object
            File file = new File(filePath);

            // Check if file exists
            if (!file.exists()) {
                throw new CustomFileNotFoundException("File not found at path: " + filePath);
            }

            // Read file content using BufferedReader
            StringBuilder content = new StringBuilder();
            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }

            reader.close();
            return content.toString();

        } catch (IOException e) {
            throw new CustomFileNotFoundException("Error reading file: " + e.getMessage());
        }
    }
}
