package com.example.newskeyword.domain.service;

import com.example.newskeyword.domain.model.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * キーワードトレンド分析を行うドメインサービス
 * 見出しリストとキーワードリストから統計情報を算出します。
 * このクラスはSeleniumやWebDriverを一切知らない純粋なドメインロジックです。
 */
public class KeywordTrendAnalyzer {

    /**
     * 見出しリストとキーワードリストから TrendReport を生成します。
     *
     * @param headlines 分析対象の見出しリスト
     * @param keywords 検索対象のキーワードリスト
     * @return TrendReport 集計結果
     */
    public TrendReport analyze(List<Headline> headlines, List<Keyword> keywords) {
        if (headlines == null || keywords == null) {
            throw new IllegalArgumentException("headlines and keywords cannot be null");
        }

        // サイトごとに見出しをグループ化
        Map<NewsSite, List<Headline>> headlinesBySite = headlines.stream()
                .collect(Collectors.groupingBy(Headline::getSite));

        List<KeywordStat> stats = new ArrayList<>();

        // サイトごと、キーワードごとに統計を算出
        for (NewsSite site : headlinesBySite.keySet()) {
            List<Headline> siteHeadlines = headlinesBySite.get(site);

            for (Keyword keyword : keywords) {
                KeywordStat stat = analyzeKeywordForSite(keyword, site, siteHeadlines);
                stats.add(stat);
            }
        }

        // キーワードが存在するが該当サイトの見出しが0件の場合のための処理
        // すべてのサイトとキーワードの組み合わせを網羅
        Set<NewsSite> allSites = headlines.stream()
                .map(Headline::getSite)
                .collect(Collectors.toSet());

        for (Keyword keyword : keywords) {
            for (NewsSite site : allSites) {
                boolean exists = stats.stream()
                        .anyMatch(s -> s.getKeyword().equals(keyword) && s.getSite().equals(site));

                if (!exists) {
                    stats.add(new KeywordStat(keyword, site, 0, OptionalInt.empty()));
                }
            }
        }

        return new TrendReport(stats, LocalDateTime.now());
    }

    /**
     * 特定のサイトにおける特定のキーワードの統計を算出します。
     *
     * @param keyword 検索キーワード
     * @param site 対象サイト
     * @param headlines そのサイトの見出しリスト
     * @return KeywordStat キーワード統計
     */
    private KeywordStat analyzeKeywordForSite(Keyword keyword, NewsSite site, List<Headline> headlines) {
        int count = 0;
        OptionalInt topRank = OptionalInt.empty();

        for (Headline headline : headlines) {
            if (containsKeyword(headline.getTitle(), keyword.getValue())) {
                count++;
                if (topRank.isEmpty()) {
                    topRank = OptionalInt.of(headline.getRank());
                } else if (headline.getRank() < topRank.getAsInt()) {
                    topRank = OptionalInt.of(headline.getRank());
                }
            }
        }

        return new KeywordStat(keyword, site, count, topRank);
    }

    /**
     * タイトルにキーワードが含まれているかを大文字小文字を区別せずにチェックします。
     *
     * @param title 見出しタイトル
     * @param keyword キーワード
     * @return boolean 含まれている場合true
     */
    private boolean containsKeyword(String title, String keyword) {
        if (title == null || keyword == null) {
            return false;
        }
        return title.toLowerCase().contains(keyword.toLowerCase());
    }
}
