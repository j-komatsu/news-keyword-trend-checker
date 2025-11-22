package com.example.newskeyword.domain.model;

import java.util.Objects;

/**
 * 対象となるニュースサイトを表すエンティティ
 * サイトID、サイト名、トップページURLを保持します。
 */
public final class NewsSite {
    private final String id;
    private final String name;
    private final String topUrl;

    public NewsSite(String id, String name, String topUrl) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("NewsSite id cannot be null or blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("NewsSite name cannot be null or blank");
        }
        if (topUrl == null || topUrl.isBlank()) {
            throw new IllegalArgumentException("NewsSite topUrl cannot be null or blank");
        }
        this.id = id;
        this.name = name;
        this.topUrl = topUrl;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getTopUrl() {
        return topUrl;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NewsSite newsSite = (NewsSite) o;
        return Objects.equals(id, newsSite.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "NewsSite{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", topUrl='" + topUrl + '\'' +
                '}';
    }
}
