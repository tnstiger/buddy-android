package app.buddy.assistant;

import java.util.Locale;

/** Locale rules for speech, separate from Android calls so they can be tested on a JDK. */
final class VoiceLanguage {
    static final String TAIWAN = "zh-TW";

    private VoiceLanguage() {}

    static boolean isTaiwan(String tag) {
        Locale locale = Locale.forLanguageTag(tag);
        return "zh".equals(locale.getLanguage()) && "TW".equals(locale.getCountry());
    }

    static String dictationHint(String tag) {
        return isTaiwan(tag) ? " Transcribe Chinese speech using Traditional Chinese (Taiwan), not Simplified Chinese."
                : "";
    }

    static String spokenHint(String tag) {
        return isTaiwan(tag) ? " When speaking Chinese, use Taiwan Mandarin pronunciation."
                : "";
    }

    static boolean hasChineseText(String text) {
        if (text == null) return false;
        boolean han = false;
        for (int i = 0; i < text.length();) {
            int code = text.codePointAt(i);
            i += Character.charCount(code);
            Character.UnicodeScript script = Character.UnicodeScript.of(code);
            if (script == Character.UnicodeScript.HIRAGANA || script == Character.UnicodeScript.KATAKANA
                    || script == Character.UnicodeScript.HANGUL) return false;
            if (script == Character.UnicodeScript.HAN) han = true;
        }
        return han;
    }

    static boolean prefersTaiwan(String tag, Locale detected, String text) {
        if (!isTaiwan(tag)) return false;
        return detected == null ? hasChineseText(text) : "zh".equals(detected.getLanguage());
    }

    /** A Mandarin voice in another country must not block selecting the user's requested Taiwan voice. */
    static boolean sameVoiceLocale(Locale desired, Locale actual, boolean requireRegion) {
        return desired.getLanguage().equals(actual.getLanguage())
                && (!requireRegion || desired.getCountry().equals(actual.getCountry()));
    }
}
