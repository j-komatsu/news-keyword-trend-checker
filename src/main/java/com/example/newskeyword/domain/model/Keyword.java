package com.example.newskeyword.domain.model;

import java.util.Objects;

/**
 * キーワードを表す値オブジェクト
 * ニュース見出しから検索対象となるキーワードを保持します。
 */
public final class Keyword {
    private final String value;

    public Keyword(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Keyword value cannot be null or blank");
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Keyword keyword = (Keyword) o;
        return Objects.equals(value, keyword.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
