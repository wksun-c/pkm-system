package com.wk.model;

public class TextNote extends Note {
    // 文本笔记特有属性：摘要
    private String summary;

    // 构造方法
    public TextNote(String title, String content) {
        super(title, content); // 调用父类构造方法
    }

    public TextNote(String title, String content, String summary) {
        super(title, content);
        this.summary = summary;
    }

    // summary的Getter和Setter
    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
        // 调用父类的setUpdatedAt方法更新修改时间
        // 注意：需要在父类中提供setUpdatedAt方法或通过其他方式更新
    }
}