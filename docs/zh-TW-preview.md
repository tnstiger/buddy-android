# Buddy（繁體中文 fork）

此分支的 Android 套件 ID 為 `app.buddy.assistant.zhtw`，與原版資料分開。它使用不同的本機連接埠，且不使用原版 GitHub 自動更新。測試語音或跨 App 操作時，建議一次只啟用一份 Buddy 的無障礙服務，不要在工作或銀行 App 測試。

這次 APK 使用上游 v3.0.0 同一份原始碼版本的 arm64 原生函式庫及其授權檔。上游 APK SHA-256 為 `57889b1aac327e80b375bd0bb3f588aa55d423129585f1a442a2bba4520008d8`；Android 資源、Java 與 DEX 依本分支重新建置。測試版使用獨立的測試簽章，不是上游發行檔，請勿用它覆蓋原版。

一般翻譯及語音改動請參考 `zh-TW` 分支；本分支另包含測試 APK 的套件隔離設定。
