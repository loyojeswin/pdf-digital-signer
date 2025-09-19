package com.pdfsigner.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "app")
public class AppProperties {
    
    private String name = "PDF Digital Signer";
    private String version = "1.0.0";
    private WindowConfig window = new WindowConfig();
    private SignatureConfig signature = new SignatureConfig();
    private ProcessingConfig processing = new ProcessingConfig();
    
    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }
    
    public WindowConfig getWindow() { return window; }
    public void setWindow(WindowConfig window) { this.window = window; }
    
    public SignatureConfig getSignature() { return signature; }
    public void setSignature(SignatureConfig signature) { this.signature = signature; }
    
    public ProcessingConfig getProcessing() { return processing; }
    public void setProcessing(ProcessingConfig processing) { this.processing = processing; }
    
    // Inner Classes
    public static class WindowConfig {
        private int width = 600;
        private int height = 500;
        private String title = "PDF Digital Signer v1.0";
        private boolean resizable = true;
        private boolean centerOnScreen = true;
        
        // Getters and setters
        public int getWidth() { return width; }
        public void setWidth(int width) { this.width = width; }
        
        public int getHeight() { return height; }
        public void setHeight(int height) { this.height = height; }
        
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        
        public boolean isResizable() { return resizable; }
        public void setResizable(boolean resizable) { this.resizable = resizable; }
        
        public boolean isCenterOnScreen() { return centerOnScreen; }
        public void setCenterOnScreen(boolean centerOnScreen) { this.centerOnScreen = centerOnScreen; }
    }
    
    public static class SignatureConfig {
        private int defaultOpacity = 80;
        private String defaultPosition = "Center";
        private String defaultPages = "FIRST_PAGE";
        private String supportedFormats = "pdf";
        
        // Getters and setters
        public int getDefaultOpacity() { return defaultOpacity; }
        public void setDefaultOpacity(int defaultOpacity) { this.defaultOpacity = defaultOpacity; }
        
        public String getDefaultPosition() { return defaultPosition; }
        public void setDefaultPosition(String defaultPosition) { this.defaultPosition = defaultPosition; }
        
        public String getDefaultPages() { return defaultPages; }
        public void setDefaultPages(String defaultPages) { this.defaultPages = defaultPages; }
        
        public String getSupportedFormats() { return supportedFormats; }
        public void setSupportedFormats(String supportedFormats) { this.supportedFormats = supportedFormats; }
    }
    
    public static class ProcessingConfig {
        private String signedFolderName = "DIGITAL_SIGNED";
        private int maxConcurrentFiles = 5;
        private boolean backupOriginal = false;
        
        // Getters and setters
        public String getSignedFolderName() { return signedFolderName; }
        public void setSignedFolderName(String signedFolderName) { this.signedFolderName = signedFolderName; }
        
        public int getMaxConcurrentFiles() { return maxConcurrentFiles; }
        public void setMaxConcurrentFiles(int maxConcurrentFiles) { this.maxConcurrentFiles = maxConcurrentFiles; }
        
        public boolean isBackupOriginal() { return backupOriginal; }
        public void setBackupOriginal(boolean backupOriginal) { this.backupOriginal = backupOriginal; }
    }
}