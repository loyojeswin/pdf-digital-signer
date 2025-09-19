package com.pdfsigner.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "pdf.signature")
public class PdfProperties {
    
    private CertificateConfig certificate = new CertificateConfig();
    private String reason = "Document digitally signed";
    private String location = "PDF Digital Signer";
    private String contactInfo = "";
    
    // Getters and setters
    public CertificateConfig getCertificate() { return certificate; }
    public void setCertificate(CertificateConfig certificate) { this.certificate = certificate; }
    
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public String getContactInfo() { return contactInfo; }
    public void setContactInfo(String contactInfo) { this.contactInfo = contactInfo; }
    
    public static class CertificateConfig {
        private String path = "";
        private String password = "";
        
        public String getPath() { return path; }
        public void setPath(String path) { this.path = path; }
        
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}