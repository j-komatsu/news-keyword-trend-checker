# News Keyword Trend Checker

## 概要

複数のニュースサイトから見出しを取得し、指定したキーワードのトレンドを分析するJavaアプリケーションです。

**クリーンアーキテクチャ / ヘキサゴナルアーキテクチャ** に基づき設計されており、Domain層には一切のUI技術（Selenium、WebDriverなど）が登場しない構成になっています。

## 技術スタック

- **言語**: Java 17
- **ビルドツール**: Maven
- **テストフレームワーク**: JUnit 5
- **UI自動化**: Selenium 4
- **WebDriver管理**: WebDriverManager（ChromeDriver自動ダウンロード）
- **ブラウザ**: Google Chrome

## アーキテクチャ

本プロジェクトはクリーンアーキテクチャの原則に従い、以下の層に分離されています：

### 1. Domain層（`domain`）
- ビジネスロジックとドメインモデルを含む
- SeleniumやWebDriverへの依存は一切なし
- モデル: `Keyword`, `NewsSite`, `Headline`, `KeywordStat`, `TrendReport`
- サービス: `KeywordTrendAnalyzer`

### 2. UseCase層（`usecase`）
- アプリケーションのユースケースを定義
- Portインターフェース（`NewsSiteScraper`, `TrendReportOutput`）で外部依存を抽象化
- DTO: `KeywordTrendCheckRequest`, `KeywordTrendCheckResponse`
- Interactor: `RunKeywordTrendCheckUseCase`

### 3. Adapter層（`adapter`）
- 外部技術（Selenium、コンソール出力）の実装を提供
- Selenium実装: `SeleniumNewsSiteScraper`
- Page Objects: `YahooNewsTopPage`, `NHKNewsTopPage`
- Presenter: `ConsoleTrendReportPresenter`

### 4. App層（`app`）
- アプリケーションのエントリポイント
- `Main.java`: CLIから実行
- `JUnitRunnerTest.java`: JUnitテスト

## プロジェクト構成

```
news-keyword-trend-checker/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/example/newskeyword/
│   │           ├── domain/
│   │           │   ├── model/
│   │           │   └── service/
│   │           ├── usecase/
│   │           │   ├── port/
│   │           │   ├── dto/
│   │           │   └── interactor/
│   │           ├── adapter/
│   │           │   ├── selenium/
│   │           │   │   └── page/
│   │           │   └── presenter/
│   │           └── app/
│   └── test/
│       └── java/
│           └── com/example/newskeyword/app/
├── pom.xml
└── README.md
```

## セットアップ

### 前提条件

- Java 17以上がインストールされていること
- Google Chromeがインストールされていること
- インターネット接続が可能であること

**注意**: Mavenのインストールは不要です。このプロジェクトにはMaven Wrapperが含まれています。

### ビルド

Windowsの場合：
```powershell
cd news-keyword-trend-checker
.\mvnw.cmd clean compile
```

Unix/Linux/Macの場合：
```bash
cd news-keyword-trend-checker
./mvnw clean compile
```

## 実行方法

### Mainクラスから実行

Windowsの場合：
```powershell
.\mvnw.cmd exec:java
```

Unix/Linux/Macの場合：
```bash
./mvnw exec:java
```

### JUnitテストから実行

Windowsの場合：
```powershell
.\mvnw.cmd test
```

Unix/Linux/Macの場合：
```bash
./mvnw test
```

## 対象ニュースサイト

現在、以下のニュースサイトに対応しています：

1. **Yahoo!ニュース** (https://news.yahoo.co.jp/)
2. **NHKニュース** (https://www3.nhk.or.jp/news/)

## 検索キーワード

デフォルトで以下のキーワードを検索します：

- AI
- 生成AI
- 半導体
- 物価

（`Main.java`や`JUnitRunnerTest.java`で変更可能）

## 出力例

```
============================================================
=== Trend Report ===
Generated at: 2025-01-22 10:30:45
============================================================

Keyword: AI
----------------------------------------
  - Yahoo!ニュース        : count= 3, topRank=2
  - NHKニュース           : count= 1, topRank=5

Keyword: 生成AI
----------------------------------------
  - Yahoo!ニュース        : count= 1, topRank=4
  - NHKニュース           : count= 0, topRank=N/A

Keyword: 半導体
----------------------------------------
  - Yahoo!ニュース        : count= 2, topRank=1
  - NHKニュース           : count= 2, topRank=3

============================================================
```

## 注意事項

### 実サイトへのアクセスについて

- このツールは実在のニュースサイトにアクセスします
- **過度なアクセス頻度は避けてください**
- 本番運用する場合は、適切な待機時間（ディレイ）を設けることを推奨します
- サイトの利用規約を遵守してください

### DOM構造の変更について

- ニュースサイトのHTML構造が変更された場合、Page Objectのセレクタ修正が必要になる場合があります
- 見出しが取得できない場合は、各Page Object（`YahooNewsTopPage`, `NHKNewsTopPage`）のCSSセレクタを確認してください

### ヘッドレスモード

デフォルトではブラウザウィンドウが表示されます。ヘッドレスモードで実行する場合は、`Main.java`の以下の行のコメントを解除してください：

```java
options.addArguments("--headless");
```

## 拡張方法

### 新しいニュースサイトを追加する場合

1. `adapter.selenium.page`パッケージに新しいPage Objectクラスを作成
2. `NewsTopPage`インターフェースを実装
3. `SeleniumNewsSiteScraper.createPageObject()`メソッドに新しいサイトIDのcaseを追加
4. `Main.java`や`JUnitRunnerTest.java`で新しい`NewsSite`インスタンスを追加

## ライセンス

このプロジェクトはサンプルコードです。自由に使用・改変してください。

## トラブルシューティング

### ChromeDriverのバージョンエラー

WebDriverManagerが自動的に適切なバージョンをダウンロードしますが、エラーが発生する場合はChromeブラウザを最新版に更新してください。

### 見出しが取得できない

ニュースサイトのDOM構造が変更された可能性があります。各Page ObjectクラスのCSSセレクタを確認し、ブラウザの開発者ツールで正しいセレクタを確認してください。

### テストがタイムアウトする

ネットワーク環境やサイトの応答速度により、タイムアウトが発生する場合があります。必要に応じてSeleniumの待機時間を調整してください。
