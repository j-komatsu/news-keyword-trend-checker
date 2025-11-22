package com.example.newskeyword.usecase.port;

import com.example.newskeyword.domain.model.Headline;
import com.example.newskeyword.domain.model.NewsSite;

import java.util.List;

/**
 * ニュースサイトから見出しを取得するためのポート（出力ポート）
 * UseCase層が外部のスクレイピング実装に依存しないためのインターフェース。
 * 実装はAdapter層（SeleniumNewsSiteScraper）で行います。
 */
public interface NewsSiteScraper {

    /**
     * 指定されたニュースサイトから見出しを取得します。
     *
     * @param site 対象のニュースサイト
     * @param limit 取得する見出しの最大件数
     * @return List<Headline> 見出しのリスト
     */
    List<Headline> fetchHeadlines(NewsSite site, int limit);
}
