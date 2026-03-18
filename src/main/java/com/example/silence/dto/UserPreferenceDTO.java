package com.example.silence.dto;

public class UserPreferenceDTO {
    
    private String theme;
    private String language;
    private String[] interests;
    private Boolean emailNotification;
    
    public UserPreferenceDTO() {
    }
    
    public String getTheme() {
        return theme;
    }
    
    public void setTheme(String theme) {
        this.theme = theme;
    }
    
    public String getLanguage() {
        return language;
    }
    
    public void setLanguage(String language) {
        this.language = language;
    }
    
    public String[] getInterests() {
        return interests;
    }
    
    public void setInterests(String[] interests) {
        this.interests = interests;
    }
    
    public Boolean getEmailNotification() {
        return emailNotification;
    }
    
    public void setEmailNotification(Boolean emailNotification) {
        this.emailNotification = emailNotification;
    }
}
