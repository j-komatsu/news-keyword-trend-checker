package com.example.newskeyword.adapter.selenium;

import com.example.newskeyword.adapter.selenium.page.NHKNewsTopPage;
import com.example.newskeyword.adapter.selenium.page.NewsTopPage;
import com.example.newskeyword.adapter.selenium.page.YahooNewsTopPage;
import com.example.newskeyword.domain.model.Headline;
import com.example.newskeyword.domain.model.NewsSite;
import com.example.newskeyword.usecase.port.NewsSiteScraper;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;

/**
 * SeleniumとPage Objectパターンを使用したニュースサイトスクレイパーの実装
 * NewsSiteScraperポートの実装として、Adapter層に配置されます。
 */
public class SeleniumNewsSiteScraper implements NewsSiteScraper {

    private final WebDriver driver;

    public SeleniumNewsSiteScraper(WebDriver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("WebDriver cannot be null");
        }
        this.driver = driver;
    }

    @Override
    public List<Headline> fetchHeadlines(NewsSite site, int limit) {
        if (site == null) {
            throw new IllegalArgumentException("NewsSite cannot be null");
        }
        if (limit < 1) {
            throw new IllegalArgumentException("limit must be >= 1");
        }

        // サイトIDに応じて適切なPage Objectを選択
        NewsTopPage page = createPageObject(site);

        // 見出しテキストを取得
        List<String> headlineTexts = page.getHeadlineTexts(limit);

        // Headlineオブジェクトのリストに変換
        List<Headline> headlines = new ArrayList<>();
        for (int i = 0; i < headlineTexts.size(); i++) {
            int rank = i + 1; // 1始まりの順位
            headlines.add(new Headline(site, headlineTexts.get(i), rank));
        }

        return headlines;
    }

    /**
     * サイトIDに基づいて適切なPage Objectを生成します。
     *
     * @param site 対象のニュースサイト
     * @return NewsTopPage Page Objectの実装
     */
    private NewsTopPage createPageObject(NewsSite site) {
        return switch (site.getId()) {
            case "yahoo" -> new YahooNewsTopPage(driver, site.getTopUrl());
            case "nhk" -> new NHKNewsTopPage(driver, site.getTopUrl());
            default -> throw new IllegalArgumentException("Unsupported site id: " + site.getId());
        };
    }
}
