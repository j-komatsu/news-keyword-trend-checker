package com.example.newskeyword.usecase.dto;

import com.example.newskeyword.domain.model.Keyword;
import com.example.newskeyword.domain.model.NewsSite;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * キーワードトレンドチェックのリクエストDTO
 * UseCaseへの入力情報を保持します。
 */
public final class KeywordTrendCheckRequest {
    private final List<Keyword> keywords;
    private final List<NewsSite> targetSites;
    private final int maxHeadlinesPerSite;

    public KeywordTrendCheckRequest(
            List<Keyword> keywords,
            List<NewsSite> targetSites,
            int maxHeadlinesPerSite) {

        if (keywords == null || keywords.isEmpty()) {
            throw new IllegalArgumentException("keywords cannot be null or empty");
        }
        if (targetSites == null || targetSites.isEmpty()) {
            throw new IllegalArgumentException("targetSites cannot be null or empty");
        }
        if (maxHeadlinesPerSite < 1) {
            throw new IllegalArgumentException("maxHeadlinesPerSite must be >= 1");
        }

        this.keywords = new ArrayList<>(keywords);
        this.targetSites = new ArrayList<>(targetSites);
        this.maxHeadlinesPerSite = maxHeadlinesPerSite;
    }

    public List<Keyword> getKeywords() {
        return Collections.unmodifiableList(keywords);
    }

    public List<NewsSite> getTargetSites() {
        return Collections.unmodifiableList(targetSites);
    }

    public int getMaxHeadlinesPerSite() {
        return maxHeadlinesPerSite;
    }
}
