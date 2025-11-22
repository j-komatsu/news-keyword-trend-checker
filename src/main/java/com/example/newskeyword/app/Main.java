package com.example.newskeyword.app;

import com.example.newskeyword.adapter.presenter.ConsoleTrendReportPresenter;
import com.example.newskeyword.adapter.selenium.SeleniumNewsSiteScraper;
import com.example.newskeyword.domain.model.Keyword;
import com.example.newskeyword.domain.model.NewsSite;
import com.example.newskeyword.domain.service.KeywordTrendAnalyzer;
import com.example.newskeyword.usecase.dto.KeywordTrendCheckRequest;
import com.example.newskeyword.usecase.interactor.RunKeywordTrendCheckUseCase;
import com.example.newskeyword.usecase.port.NewsSiteScraper;
import com.example.newskeyword.usecase.port.TrendReportOutput;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Arrays;
import java.util.List;

/**
 * アプリケーションのエントリポイント
 * WebDriverを初期化し、ニュースサイトとキーワードを設定して、
 * キーワードトレンドチェックを実行します。
 */
public class Main {

    public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // WebDriverManagerでChromeDriverを自動セットアップ
            WebDriverManager.chromedriver().setup();

            // ChromeOptionsの設定（必要に応じてヘッドレスモードに変更可能）
            ChromeOptions options = new ChromeOptions();
            // options.addArguments("--headless"); // ヘッドレスモードの場合はコメント解除
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--lang=ja");

            driver = new ChromeDriver(options);

            // 対象ニュースサイトのリスト
            List<NewsSite> targetSites = Arrays.asList(
                    new NewsSite("yahoo", "Yahoo!ニュース", "https://news.yahoo.co.jp/"),
                    new NewsSite("nhk", "NHKニュース", "https://www3.nhk.or.jp/news/")
            );

            // 検索対象のキーワードリスト
            List<Keyword> keywords = Arrays.asList(
                    new Keyword("AI"),
                    new Keyword("生成AI"),
                    new Keyword("半導体"),
                    new Keyword("物価")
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
            System.out.println("Starting keyword trend check...");
            System.out.println();
            useCase.run(request);
            System.out.println("Keyword trend check completed successfully.");

        } catch (Exception e) {
            System.err.println("Error occurred during execution: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // WebDriverのクリーンアップ
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
