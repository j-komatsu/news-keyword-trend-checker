package com.example.newskeyword.app;

import com.example.newskeyword.adapter.presenter.ConsoleTrendReportPresenter;
import com.example.newskeyword.adapter.selenium.SeleniumNewsSiteScraper;
import com.example.newskeyword.domain.model.Keyword;
import com.example.newskeyword.domain.model.KeywordStat;
import com.example.newskeyword.domain.model.NewsSite;
import com.example.newskeyword.domain.model.TrendReport;
import com.example.newskeyword.domain.service.KeywordTrendAnalyzer;
import com.example.newskeyword.usecase.dto.KeywordTrendCheckRequest;
import com.example.newskeyword.usecase.dto.KeywordTrendCheckResponse;
import com.example.newskeyword.usecase.interactor.RunKeywordTrendCheckUseCase;
import com.example.newskeyword.usecase.port.NewsSiteScraper;
import com.example.newskeyword.usecase.port.TrendReportOutput;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * キーワードトレンドチェック機能のJUnitテスト
 * 実際のニュースサイトにアクセスし、ユースケースの動作を検証します。
 */
class JUnitRunnerTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        // WebDriverManagerでChromeDriverをセットアップ
        WebDriverManager.chromedriver().setup();

        // ChromeOptionsの設定（ヘッドレスモード推奨）
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--lang=ja");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        driver = new ChromeDriver(options);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void testKeywordTrendCheck() {
        // 対象ニュースサイトのリスト
        List<NewsSite> targetSites = Arrays.asList(
                new NewsSite("yahoo", "Yahoo!ニュース", "https://news.yahoo.co.jp/"),
                new NewsSite("nhk", "NHKニュース", "https://www3.nhk.or.jp/news/")
        );

        // 検索対象のキーワードリスト
        List<Keyword> keywords = Arrays.asList(
                new Keyword("AI"),
                new Keyword("生成AI"),
                new Keyword("半導体")
        );

        // 依存オブジェクトの生成
        NewsSiteScraper scraper = new SeleniumNewsSiteScraper(driver);
        KeywordTrendAnalyzer analyzer = new KeywordTrendAnalyzer();
        TrendReportOutput output = new ConsoleTrendReportPresenter();

        // ユースケースの生成
        RunKeywordTrendCheckUseCase useCase = new RunKeywordTrendCheckUseCase(
                scraper, analyzer, output
        );

        // リクエストの作成
        KeywordTrendCheckRequest request = new KeywordTrendCheckRequest(
                keywords,
                targetSites,
                10  // 各サイトから最大10件の見出しを取得
        );

        // ユースケースの実行
        KeywordTrendCheckResponse response = useCase.run(request);

        // 検証
        assertNotNull(response, "Response should not be null");

        TrendReport report = response.getTrendReport();
        assertNotNull(report, "TrendReport should not be null");
        assertNotNull(report.getGeneratedAt(), "GeneratedAt should not be null");
        assertNotNull(report.getStats(), "Stats should not be null");

        // 統計情報が存在することを確認
        assertFalse(report.getStats().isEmpty(), "Stats should not be empty");

        // 少なくとも1件のKeywordStatが存在し、count >= 0であることを確認
        boolean hasValidStat = report.getStats().stream()
                .anyMatch(stat -> stat.getCount() >= 0);
        assertTrue(hasValidStat, "At least one KeywordStat should have count >= 0");

        // サイト×キーワードの組み合わせ数を確認
        // 期待値: targetSites.size() × keywords.size()
        int expectedStatCount = targetSites.size() * keywords.size();
        assertTrue(report.getStats().size() >= expectedStatCount,
                "Stats count should be at least " + expectedStatCount);

        // 各統計の妥当性を確認
        for (KeywordStat stat : report.getStats()) {
            assertNotNull(stat.getKeyword(), "Keyword should not be null");
            assertNotNull(stat.getSite(), "Site should not be null");
            assertTrue(stat.getCount() >= 0, "Count should be >= 0");
            assertNotNull(stat.getTopRank(), "TopRank should not be null (can be empty)");

            // countが0より大きい場合、topRankが存在するべき
            if (stat.getCount() > 0) {
                assertTrue(stat.getTopRank().isPresent(),
                        "TopRank should be present when count > 0");
                assertTrue(stat.getTopRank().getAsInt() >= 1,
                        "TopRank should be >= 1");
            }
        }

        System.out.println("Test completed successfully.");
    }
}
