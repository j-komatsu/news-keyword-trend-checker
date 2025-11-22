package com.example.newskeyword.domain.model;

import java.util.Objects;

/**
 * 1件のニュース見出しを表すエンティティ
 * サイト、タイトル、順位（ページ内での表示順）を保持します。
 */
public final class Headline {
    private final NewsSite site;
    private final String title;
    private final int rank;

    public Headline(NewsSite site, String title, int rank) {
        if (site == null) {
            throw new IllegalArgumentException("Headline site cannot be null");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Headline title cannot be null or blank");
        }
        if (rank < 1) {
            throw new IllegalArgumentException("Headline rank must be >= 1");
        }
        this.site = site;
        this.title = title;
        this.rank = rank;
    }

    public NewsSite getSite() {
        return site;
    }

    public String getTitle() {
        return title;
    }

    public int getRank() {
        return rank;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Headline headline = (Headline) o;
        return rank == headline.rank &&
                Objects.equals(site, headline.site) &&
                Objects.equals(title, headline.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(site, title, rank);
    }

    @Override
    public String toString() {
        return "Headline{" +
                "site=" + site.getId() +
                ", title='" + title + '\'' +
                ", rank=" + rank +
                '}';
    }
}
