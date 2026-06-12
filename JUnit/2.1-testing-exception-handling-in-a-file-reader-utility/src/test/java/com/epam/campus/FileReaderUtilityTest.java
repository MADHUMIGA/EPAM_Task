package com.epam.campus;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;

import java.io.*;
import java.nio.file.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;



import java.nio.charset.StandardCharsets;


/**
 * Unit test for FileReaderUtility.
 */

import org.junit.jupiter.api.*;
import java.nio.file.Path;

import org.junit.jupiter.api.*;

import java.io.File;
import java.io.FileWriter;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.io.Writer;


@DisplayName("FileReaderUtility Comprehensive Test Suite")
class FileReaderUtilityTest {

    private FileReaderUtility fileReaderUtility;

    @BeforeEach
    void setUp() {
        fileReaderUtility = new FileReaderUtility();
    }

    @TempDir
    Path tempDir;

    // ===============================
    // SUCCESS TESTS
    // ===============================

    @Test
    void shouldReadSingleLineFile() throws Exception {

        File file = tempDir.resolve("single.txt").toFile();

        try (FileWriter writer = new FileWriter(file)) {
            writer.write("Hello World");
        }

        String result =
                fileReaderUtility.readFile(file.getAbsolutePath());

        assertEquals("Hello World\n", result);
    }

    @Test
    void shouldReadMultipleLines() throws Exception {

        File file = tempDir.resolve("multi.txt").toFile();

        try (FileWriter writer = new FileWriter(file)) {
            writer.write("Line1\n");
            writer.write("Line2");
        }

        String result =
                fileReaderUtility.readFile(file.getAbsolutePath());

        assertEquals("Line1\nLine2\n", result);
    }

    @Test
    void shouldReturnEmptyString_ForEmptyFile() throws Exception {

        File file = tempDir.resolve("empty.txt").toFile();
        file.createNewFile();

        String result =
                fileReaderUtility.readFile(file.getAbsolutePath());

        assertEquals("", result);
    }

    // ===============================
    // UNICODE / ENCODING TEST
    // ===============================

    @Test
    void shouldReadUnicodeCharacters() throws Exception {

        File file = tempDir.resolve("unicode.txt").toFile();

        try (Writer writer =
                     new OutputStreamWriter(
                             new FileOutputStream(file),
                             StandardCharsets.UTF_8)) {

            writer.write("こんにちは\n");
            writer.write("€ symbol");
        }

        String result =
                fileReaderUtility.readFile(file.getAbsolutePath());

        assertTrue(result.contains("こんにちは"));
        assertTrue(result.contains("€"));
    }

    // ===============================
    // EXCEPTION TESTS
    // ===============================

    @Test
    void shouldThrowException_WhenFileDoesNotExist() {

        String invalidPath =
                tempDir.resolve("missing.txt").toString();

        CustomFileNotFoundException exception =
                assertThrows(CustomFileNotFoundException.class,
                        () -> fileReaderUtility.readFile(invalidPath));

        assertTrue(exception.getMessage()
                .contains("File not found"));
    }

    @Test
    void shouldThrowException_WhenDirectoryProvided() {

        String directoryPath = tempDir.toString();

        CustomFileNotFoundException exception =
                assertThrows(CustomFileNotFoundException.class,
                        () -> fileReaderUtility.readFile(directoryPath));

        assertTrue(exception.getMessage()
                .contains("Error reading file"));
    }

    // ===============================
    // SPECIAL CHARACTER FILE NAME
    // ===============================

    @Test
    void shouldHandleSpecialCharactersInFileName() throws Exception {

        File file =
                tempDir.resolve("file @#$%^&().txt").toFile();

        file.createNewFile();

        String result =
                fileReaderUtility.readFile(file.getAbsolutePath());

        assertEquals("", result);
    }

    // ===============================
    // LARGE FILE TEST (NON-FLAKY)
    // ===============================

    @Test
    void shouldReadLargeFileSuccessfully() throws Exception {

        File file = tempDir.resolve("large.txt").toFile();

        try (FileWriter writer = new FileWriter(file)) {
            for (int i = 0; i < 50000; i++) {
                writer.write("Line " + i + "\n");
            }
        }

        String result =
                fileReaderUtility.readFile(file.getAbsolutePath());

        assertTrue(result.contains("Line 49999"));
        assertEquals(50000,
                result.lines().count());
    }
}
