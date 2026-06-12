package com.epam.campus;

public interface FileReaderService {
    void readFile(String filePath) throws FileReadingException;
}