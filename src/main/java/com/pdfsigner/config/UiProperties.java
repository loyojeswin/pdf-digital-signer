package com.pdfsigner.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "ui")
public class UiProperties {
    
    private String theme = "system";
    private FontConfig font = new FontConfig();
    private boolean showTooltips = true;
    private boolean confirmActions = true;
    
    // Getters and setters
    public String getTheme() { return theme; }
    public void setTheme(String theme) { this.theme = theme; }
    
    public FontConfig getFont() { return font; }
    public void setFont(FontConfig font) { this.font = font; }
    
    public boolean isShowTooltips() { return showTooltips; }
    public void setShowTooltips(boolean showTooltips) { this.showTooltips = showTooltips; }
    
    public boolean isConfirmActions() { return confirmActions; }
    public void setConfirmActions(boolean confirmActions) { this.confirmActions = confirmActions; }
    
    public static class FontConfig {
        private String family = "Arial";
        private int size = 12;
        
        public String getFamily() { return family; }
        public void setFamily(String family) { this.family = family; }
        
        public int getSize() { return size; }
        public void setSize(int size) { this.size = size; }
    }
}