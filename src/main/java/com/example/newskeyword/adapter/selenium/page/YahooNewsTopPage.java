package com.example.newskeyword.adapter.selenium.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

/**
 * Yahoo!ニュースのトップページを操作するPage Object
 * https://news.yahoo.co.jp/ から見出しを取得します。
 */
public class YahooNewsTopPage implements NewsTopPage {

    private final WebDriver driver;
    private final String url;

    public YahooNewsTopPage(WebDriver driver, String url) {
        this.driver = driver;
        this.url = url;
    }

    @Override
    public List<String> getHeadlineTexts(int limit) {
        driver.get(url);

        // ページ読み込み待機（簡易的な待機）
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Yahoo!ニュースの見出し要素を取得
        // 記事リンクから見出しテキストを取得
        List<WebElement> elements = driver.findElements(
                By.cssSelector("a[href*='/articles/']")
        );

        List<String> headlines = new ArrayList<>();
        int count = 0;

        for (WebElement element : elements) {
            if (count >= limit) {
                break;
            }
            String text = element.getText();

            // メタデータ（日付、メディア名）を除去
            text = cleanHeadlineText(text);

            // テキストが10文字以上あるものだけを見出しとして扱う
            if (text != null && !text.isBlank() && text.length() >= 10) {
                headlines.add(text.trim());
                count++;
            }
        }

        return headlines;
    }

    /**
     * 見出しテキストから日付やメディア名などのメタデータを除去します
     */
    private String cleanHeadlineText(String text) {
        if (text == null) {
            return "";
        }

        // 改行で分割して最初の行（見出し本文）のみを取得
        String[] lines = text.split("\n");
        if (lines.length > 0) {
            return lines[0].trim();
        }

        return text.trim();
    }
}
