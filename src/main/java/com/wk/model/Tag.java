package com.wk.model;

public class Tag {
    private Long id;
    private String name;

    // 无参构造方法
    public Tag() {
    }

    // 有参构造方法
    public Tag(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getter和Setter方法
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // 重写equals和hashCode方法，用于集合操作
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tag tag = (Tag) o;
        return id.equals(tag.id) && name.equals(tag.name);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, name);
    }
}


