package com.example.newskeyword.usecase.interactor;

import com.example.newskeyword.domain.model.Headline;
import com.example.newskeyword.domain.model.NewsSite;
import com.example.newskeyword.domain.model.TrendReport;
import com.example.newskeyword.domain.service.KeywordTrendAnalyzer;
import com.example.newskeyword.usecase.dto.KeywordTrendCheckRequest;
import com.example.newskeyword.usecase.dto.KeywordTrendCheckResponse;
import com.example.newskeyword.usecase.port.NewsSiteScraper;
import com.example.newskeyword.usecase.port.TrendReportOutput;

import java.util.ArrayList;
import java.util.List;

/**
 * キーワードトレンドチェックのユースケース実装
 * 複数のニュースサイトから見出しを取得し、キーワード統計を分析し、レポートを出力します。
 */
public class RunKeywordTrendCheckUseCase {

    private final NewsSiteScraper scraper;
    private final KeywordTrendAnalyzer analyzer;
    private final TrendReportOutput output;

    /**
     * コンストラクタ
     *
     * @param scraper ニュースサイトスクレイパー（ポート）
     * @param analyzer キーワードトレンド分析サービス
     * @param output トレンドレポート出力（ポート）
     */
    public RunKeywordTrendCheckUseCase(
            NewsSiteScraper scraper,
            KeywordTrendAnalyzer analyzer,
            TrendReportOutput output) {

        if (scraper == null) {
            throw new IllegalArgumentException("scraper cannot be null");
        }
        if (analyzer == null) {
            throw new IllegalArgumentException("analyzer cannot be null");
        }
        if (output == null) {
            throw new IllegalArgumentException("output cannot be null");
        }

        this.scraper = scraper;
        this.analyzer = analyzer;
        this.output = output;
    }

    /**
     * ユースケースを実行します。
     *
     * @param request リクエストDTO
     * @return KeywordTrendCheckResponse レスポンスDTO
     */
    public KeywordTrendCheckResponse run(KeywordTrendCheckRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("request cannot be null");
        }

        // 1. 全サイトから見出しを取得
        List<Headline> allHeadlines = new ArrayList<>();
        for (NewsSite site : request.getTargetSites()) {
            List<Headline> headlines = scraper.fetchHeadlines(site, request.getMaxHeadlinesPerSite());
            allHeadlines.addAll(headlines);
        }

        // 2. キーワードトレンドを分析
        TrendReport report = analyzer.analyze(allHeadlines, request.getKeywords());

        // 3. レポートを出力
        output.present(report);

        // 4. レスポンスを返却
        return new KeywordTrendCheckResponse(report);
    }
}
