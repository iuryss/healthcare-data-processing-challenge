package com.intuitivecare.teste1.config;

public class AppConfig {

    private final String ansBaseUrl;
    private final String downloadPath;
    private final String extractPath;
    private final String outputPath;

    public AppConfig(String ansBaseUrl, String downloadPath, String extractPath, String outputPath) {
        this.ansBaseUrl = ansBaseUrl;
        this.downloadPath = downloadPath;
        this.extractPath = extractPath;
        this.outputPath = outputPath;
    }

    public String getAnsBaseUrl() {
        return ansBaseUrl;
    }

    public String getDownloadPath() {
        return downloadPath;
    }

    public String getExtractPath() {
        return extractPath;
    }

    public String getOutputPath() {
        return outputPath;
    }
}
