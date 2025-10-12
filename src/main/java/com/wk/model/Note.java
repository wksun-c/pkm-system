package com.wk.model;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

public class Note {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    // 体现关联关系：一个Note有多个Tag
    private Set<Tag> tags = new HashSet<>();

    // 构造方法
    public Note(String title, String content) {
        this.title = title;
        this.content = content;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // 无参构造方法
    public Note() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Getter 和 Setter 方法
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
        // 更新修改时间
        this.updatedAt = LocalDateTime.now();
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
        // 更新修改时间
        this.updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // 创建时间不允许外部修改，所以没有setter方法

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public Set<Tag> getTags() {
        // 返回一个新的集合，避免外部直接修改内部集合
        return new HashSet<>(tags);
    }

    public void addTag(Tag tag) {
        if (tag != null) {
            this.tags.add(tag);
            this.updatedAt = LocalDateTime.now();
        }
    }

    public void removeTag(Tag tag) {
        if (tag != null) {
            this.tags.remove(tag);
            this.updatedAt = LocalDateTime.now();
        }
    }
}


