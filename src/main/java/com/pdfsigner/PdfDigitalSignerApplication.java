package com.pdfsigner;

import com.pdfsigner.config.AppProperties;
import com.pdfsigner.config.PdfProperties;
import com.pdfsigner.config.UiProperties;
import com.pdfsigner.ui.PDFSignerFrame;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

import javax.swing.*;

@SpringBootApplication
@EnableConfigurationProperties({AppProperties.class, UiProperties.class, PdfProperties.class})
public class PdfDigitalSignerApplication {

    public static void main(String[] args) {
        // Set system properties for Swing
        System.setProperty("java.awt.headless", "false");
        System.setProperty("apple.laf.useScreenMenuBar", "true");
        System.setProperty("apple.awt.application.name", "PDF Digital Signer");
        
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Could not set system look and feel: " + e.getMessage());
        }
        
        SpringApplication app = new SpringApplication(PdfDigitalSignerApplication.class);
        app.setHeadless(false);
        app.run(args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(ApplicationContext ctx) {
        return args -> {
            SwingUtilities.invokeLater(() -> {
                try {
                    PDFSignerFrame frame = ctx.getBean(PDFSignerFrame.class);
                    frame.setVisible(true);
                } catch (Exception e) {
                    System.err.println("Failed to start GUI: " + e.getMessage());
                    e.printStackTrace();
                    System.exit(1);
                }
            });
        };
    }
}