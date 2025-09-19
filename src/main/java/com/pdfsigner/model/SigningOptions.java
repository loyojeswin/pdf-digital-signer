package com.pdfsigner.model;

public class SigningOptions {
    
    public enum PageOption {
        FIRST_PAGE, LAST_PAGE, ALL_PAGES
    }
    
    private PageOption pageOption = PageOption.FIRST_PAGE;
    private String position = "Center";
    private int opacity = 80;
    
    // Constructors
    public SigningOptions() {}
    
    public SigningOptions(PageOption pageOption, String position, int opacity) {
        this.pageOption = pageOption;
        this.position = position;
        this.opacity = opacity;
    }
    
    // Getters and setters
    public PageOption getPageOption() { return pageOption; }
    public void setPageOption(PageOption pageOption) { this.pageOption = pageOption; }
    
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    
    public int getOpacity() { return opacity; }
    public void setOpacity(int opacity) { this.opacity = opacity; }
    
    @Override
    public String toString() {
        return String.format("SigningOptions{pageOption=%s, position='%s', opacity=%d}", 
                pageOption, position, opacity);
    }
}