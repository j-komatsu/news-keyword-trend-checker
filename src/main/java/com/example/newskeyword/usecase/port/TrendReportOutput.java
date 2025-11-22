package com.example.newskeyword.usecase.port;

import com.example.newskeyword.domain.model.TrendReport;

/**
 * トレンドレポートを出力するためのポート（出力ポート）
 * UseCase層が出力先（コンソール、ファイル等）に依存しないためのインターフェース。
 * 実装はAdapter層（ConsoleTrendReportPresenter）で行います。
 */
public interface TrendReportOutput {

    /**
     * トレンドレポートを出力します。
     *
     * @param report 出力するトレンドレポート
     */
    void present(TrendReport report);
}
