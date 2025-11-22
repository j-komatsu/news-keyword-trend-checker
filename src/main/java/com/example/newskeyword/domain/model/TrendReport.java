package com.example.newskeyword.domain.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * 全体の集計結果を表すエンティティ
 * 複数のKeywordStatと生成日時を保持します。
 */
public final class TrendReport {
    private final List<KeywordStat> stats;
    private final LocalDateTime generatedAt;

    public TrendReport(List<KeywordStat> stats, LocalDateTime generatedAt) {
        if (stats == null) {
            throw new IllegalArgumentException("TrendReport stats cannot be null");
        }
        if (generatedAt == null) {
            throw new IllegalArgumentException("TrendReport generatedAt cannot be null");
        }
        this.stats = new ArrayList<>(stats);
        this.generatedAt = generatedAt;
    }

    public List<KeywordStat> getStats() {
        return Collections.unmodifiableList(stats);
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TrendReport that = (TrendReport) o;
        return Objects.equals(stats, that.stats) &&
                Objects.equals(generatedAt, that.generatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(stats, generatedAt);
    }

    @Override
    public String toString() {
        return "TrendReport{" +
                "statsCount=" + stats.size() +
                ", generatedAt=" + generatedAt +
                '}';
    }
}
