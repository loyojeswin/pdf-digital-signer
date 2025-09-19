package com.pdfsigner.service;

import com.pdfsigner.config.AppProperties;
import com.pdfsigner.config.PdfProperties;
import com.pdfsigner.model.SigningOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class PdfSigningService {
    
    private static final Logger logger = LoggerFactory.getLogger(PdfSigningService.class);
    
    @Autowired
    private AppProperties appProperties;
    
    @Autowired
    private PdfProperties pdfProperties;
    
    private final Executor executor = Executors.newFixedThreadPool(3);
    
    public List<File> findPdfFiles(File directory) {
        try (Stream<Path> paths = Files.walk(directory.toPath(), 1)) {
            return paths
                .filter(Files::isRegularFile)
                .filter(this::isPdfFile)
                .map(Path::toFile)
                .collect(Collectors.toList());
        } catch (IOException e) {
            logger.error("Error finding PDF files in directory: {}", directory.getAbsolutePath(), e);
            return List.of();
        }
    }
    
    private boolean isPdfFile(Path path) {
        String fileName = path.getFileName().toString().toLowerCase();
        return appProperties.getSignature().getSupportedFormats()
                .toLowerCase()
                .contains("pdf") && fileName.endsWith(".pdf");
    }
    
    public Path createSignedFolder(File baseDirectory) throws IOException {
        String folderName = appProperties.getProcessing().getSignedFolderName();
        Path signedFolder = Paths.get(baseDirectory.getAbsolutePath(), folderName);
        
        if (!Files.exists(signedFolder)) {
            Files.createDirectory(signedFolder);
            logger.info("Created {} folder: {}", folderName, signedFolder);
        }
        return signedFolder;
    }
    
    public CompletableFuture<Void> signPdfAsync(File pdfFile, Path destinationFolder, SigningOptions options) {
        return CompletableFuture.runAsync(() -> {
            try {
                signPdf(pdfFile, destinationFolder, options);
            } catch (IOException e) {
                logger.error("Failed to sign PDF: {}", pdfFile.getName(), e);
                throw new RuntimeException(e);
            }
        }, executor);
    }
    
    public void signPdf(File pdfFile, Path destinationFolder, SigningOptions options) throws IOException {
        String fileName = pdfFile.getName();
        String baseName = fileName.substring(0, fileName.lastIndexOf('.'));
        String signedFileName = baseName + "_signed.pdf";
        
        Path targetPath = destinationFolder.resolve(signedFileName);
        
        // Backup original if configured
        if (appProperties.getProcessing().isBackupOriginal()) {
            backupOriginalFile(pdfFile, destinationFolder);
        }
        
        // Mock implementation - replace with actual PDF signing
        Files.copy(pdfFile.toPath(), targetPath, StandardCopyOption.REPLACE_EXISTING);
        
        logger.info("Signed PDF: {} -> {} with options: {}", fileName, signedFileName, options);
        logger.debug("Signature details - Reason: {}, Location: {}", 
                pdfProperties.getReason(), pdfProperties.getLocation());
    }
    
    private void backupOriginalFile(File originalFile, Path backupFolder) throws IOException {
        Path backupPath = backupFolder.resolve("originals");
        if (!Files.exists(backupPath)) {
            Files.createDirectory(backupPath);
        }
        
        Path backupFile = backupPath.resolve(originalFile.getName());
        Files.copy(originalFile.toPath(), backupFile, StandardCopyOption.REPLACE_EXISTING);
        logger.debug("Backed up original file: {}", originalFile.getName());
    }
    
    public SigningOptions getDefaultSigningOptions() {
        SigningOptions options = new SigningOptions();
        
        try {
            options.setPageOption(SigningOptions.PageOption.valueOf(
                    appProperties.getSignature().getDefaultPages()));
        } catch (IllegalArgumentException e) {
            logger.warn("Invalid default page option, using FIRST_PAGE");
            options.setPageOption(SigningOptions.PageOption.FIRST_PAGE);
        }
        
        options.setPosition(appProperties.getSignature().getDefaultPosition());
        options.setOpacity(appProperties.getSignature().getDefaultOpacity());
        
        return options;
    }
}