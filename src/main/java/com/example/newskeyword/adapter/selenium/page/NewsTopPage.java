package com.example.newskeyword.adapter.selenium.page;

import java.util.List;

/**
 * ニュースサイトのトップページを表すインターフェース
 * Page Objectパターンに基づき、各ニュースサイトごとに実装を提供します。
 */
public interface NewsTopPage {

    /**
     * 見出しテキストのリストを取得します。
     *
     * @param limit 取得する見出しの最大件数
     * @return List<String> 見出しテキストのリスト
     */
    List<String> getHeadlineTexts(int limit);
}
