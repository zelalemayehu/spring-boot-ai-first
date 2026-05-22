package com.example.aiexample1.entity;

public class TopLanguage {

    private String language;
    private int year;

    public TopLanguage() {
    }

    public TopLanguage(String language, int year) {
        this.language = language;
        this.year = year;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
