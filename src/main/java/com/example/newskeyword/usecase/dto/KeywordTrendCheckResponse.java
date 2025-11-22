package com.example.newskeyword.usecase.dto;

import com.example.newskeyword.domain.model.TrendReport;

/**
 * キーワードトレンドチェックのレスポンスDTO
 * UseCaseからの出力情報を保持します。
 */
public final class KeywordTrendCheckResponse {
    private final TrendReport trendReport;

    public KeywordTrendCheckResponse(TrendReport trendReport) {
        if (trendReport == null) {
            throw new IllegalArgumentException("trendReport cannot be null");
        }
        this.trendReport = trendReport;
    }

    public TrendReport getTrendReport() {
        return trendReport;
    }
}
