package com.example.newskeyword.adapter.presenter;

import com.example.newskeyword.domain.model.Keyword;
import com.example.newskeyword.domain.model.KeywordStat;
import com.example.newskeyword.domain.model.TrendReport;
import com.example.newskeyword.usecase.port.TrendReportOutput;

import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * コンソールにトレンドレポートを出力するPresenterの実装
 * TrendReportOutputポートの実装として、Adapter層に配置されます。
 */
public class ConsoleTrendReportPresenter implements TrendReportOutput {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void present(TrendReport report) {
        if (report == null) {
            throw new IllegalArgumentException("TrendReport cannot be null");
        }

        System.out.println("=".repeat(60));
        System.out.println("=== Trend Report ===");
        System.out.println("Generated at: " + report.getGeneratedAt().format(FORMATTER));
        System.out.println("=".repeat(60));
        System.out.println();

        // キーワードごとにグループ化
        Map<Keyword, List<KeywordStat>> statsByKeyword = report.getStats().stream()
                .collect(Collectors.groupingBy(
                        KeywordStat::getKeyword,
                        LinkedHashMap::new,
                        Collectors.toList()
                ));

        // キーワードごとに出力
        for (Map.Entry<Keyword, List<KeywordStat>> entry : statsByKeyword.entrySet()) {
            Keyword keyword = entry.getKey();
            List<KeywordStat> stats = entry.getValue();

            System.out.println("Keyword: " + keyword.getValue());
            System.out.println("-".repeat(40));

            for (KeywordStat stat : stats) {
                String siteName = stat.getSite().getName();
                int count = stat.getCount();
                String topRankStr = stat.getTopRank().isPresent()
                        ? String.valueOf(stat.getTopRank().getAsInt())
                        : "N/A";

                System.out.printf("  - %-20s: count=%2d, topRank=%s%n",
                        siteName, count, topRankStr);
            }

            System.out.println();
        }

        System.out.println("=".repeat(60));
    }
}
