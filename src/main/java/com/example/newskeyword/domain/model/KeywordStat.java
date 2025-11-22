package com.example.newskeyword.domain.model;

import java.util.Objects;
import java.util.OptionalInt;

/**
 * 「サイト × キーワード」ごとの集計結果を表すエンティティ
 * キーワードの出現回数と最初に登場した順位を保持します。
 */
public final class KeywordStat {
    private final Keyword keyword;
    private final NewsSite site;
    private final int count;
    private final OptionalInt topRank;

    public KeywordStat(Keyword keyword, NewsSite site, int count, OptionalInt topRank) {
        if (keyword == null) {
            throw new IllegalArgumentException("KeywordStat keyword cannot be null");
        }
        if (site == null) {
            throw new IllegalArgumentException("KeywordStat site cannot be null");
        }
        if (count < 0) {
            throw new IllegalArgumentException("KeywordStat count must be >= 0");
        }
        if (topRank == null) {
            throw new IllegalArgumentException("KeywordStat topRank cannot be null");
        }
        this.keyword = keyword;
        this.site = site;
        this.count = count;
        this.topRank = topRank;
    }

    public Keyword getKeyword() {
        return keyword;
    }

    public NewsSite getSite() {
        return site;
    }

    public int getCount() {
        return count;
    }

    public OptionalInt getTopRank() {
        return topRank;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        KeywordStat that = (KeywordStat) o;
        return count == that.count &&
                Objects.equals(keyword, that.keyword) &&
                Objects.equals(site, that.site) &&
                Objects.equals(topRank, that.topRank);
    }

    @Override
    public int hashCode() {
        return Objects.hash(keyword, site, count, topRank);
    }

    @Override
    public String toString() {
        return "KeywordStat{" +
                "keyword=" + keyword +
                ", site=" + site.getId() +
                ", count=" + count +
                ", topRank=" + (topRank.isPresent() ? topRank.getAsInt() : "N/A") +
                '}';
    }
}
