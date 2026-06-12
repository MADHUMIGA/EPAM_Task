package com.epam.campus;

public class FileReaderConfig {

    private final String encoding;
    private final long maxFileSize;

    private FileReaderConfig(Builder builder) {
        this.encoding = builder.encoding;
        this.maxFileSize = builder.maxFileSize;
    }

    public String getEncoding() {
        return encoding;
    }

    public long getMaxFileSize() {
        return maxFileSize;
    }

    public static class Builder {
        private String encoding = "UTF-8";              // default
        private long maxFileSize = 5 * 1024 * 1024;     // default 5MB

        public Builder encoding(String encoding) {
            this.encoding = encoding;
            return this;
        }

        public Builder maxFileSize(long size) {
            this.maxFileSize = size;
            return this;
        }

        public FileReaderConfig build() {
            return new FileReaderConfig(this);
        }
    }
}
