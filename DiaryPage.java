package com.springboot.model;

public class DiaryPage {
    private String title;
    private String content;
    private String imagePath; // เส้นทางรูปภาพ
    private String date; // วันที่

    public DiaryPage() {
    }

    public DiaryPage(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public DiaryPage(String title, String content, String imagePath, String date) {
        this.title = title;
        this.content = content;
        this.imagePath = imagePath;
        this.date = date;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "DiaryPage{" +
                "title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", imagePath='" + imagePath + '\'' +
                ", date='" + date + '\'' +
                '}';
    }
}