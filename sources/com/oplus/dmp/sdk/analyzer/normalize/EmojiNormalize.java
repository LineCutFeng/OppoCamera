package com.oplus.dmp.sdk.analyzer.normalize;

import android.text.TextUtils;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public class EmojiNormalize implements INormalize {
    private static final String ARROW_SYMBOL = "[\\u2194-\\u2199\\u21A9-\\u21AA]\\uFE0F?";
    private static final String CJK_SYMBOL = "[\\u3030\\u303D]\\uFE0F?";
    private static final String CLOSED_CJK_AND_MONTH_SYMBOL = "[\\u3297\\u3299]\\uFE0F?";
    private static final String CLOSED_IDEOGRAPHIC_SYMBOL = "[\\uD83C\\uDE01\\uD83C\\uDE02\\uD83C\\uDE1A\\uD83C\\uDE2F\\uD83C\\uDE32-\\uD83C\\uDE3A\\uD83C\\uDE50\\uD83C\\uDE51]\\uFE0F?";
    private static final String CLOSED_SYMBOL = "\\u24C2\\uFE0F?";
    private static final String COMMON_AND_SHAPE_SYMBOL = "[\\uD83C\\uDF00-\\uD83D\\uDDFF]|[\\uD83E\\uDD00-\\uD83E\\uDDFF]";
    private static final String DECORATION_SYMBOL = "[\\u2700-\\u27BF]\\uFE0F?";
    private static final Pattern EMOJI_PATTERN = Pattern.compile("[\\uD83C\\uDF00-\\uD83D\\uDDFF]|[\\uD83E\\uDD00-\\uD83E\\uDDFF]|[\\uD83D\\uDE00-\\uD83D\\uDE4F]|[\\uD83D\\uDE80-\\uD83D\\uDEFF]|[\\u2600-\\u26FF]\\uFE0F?|[\\u2700-\\u27BF]\\uFE0F?|\\u24C2\\uFE0F?|[\\uD83C\\uDDE6-\\uD83C\\uDDFF]{1,2}|[\\uD83C\\uDD70\\uD83C\\uDD71\\uD83C\\uDD7E\\uD83C\\uDD7F\\uD83C\\uDD8E\\uD83C\\uDD91-\\uD83C\\uDD9A]\\uFE0F?|[\\u0023\\u002A\\u0030-\\u0039]\\uFE0F?\\u20E3|[\\u2194-\\u2199\\u21A9-\\u21AA]\\uFE0F?|[\\u2B05-\\u2B07\\u2B1B\\u2B1C\\u2B50\\u2B55]\\uFE0F?|[\\u2934\\u2935]\\uFE0F?|[\\u3030\\u303D]\\uFE0F?|[\\u3297\\u3299]\\uFE0F?|[\\uD83C\\uDE01\\uD83C\\uDE02\\uD83C\\uDE1A\\uD83C\\uDE2F\\uD83C\\uDE32-\\uD83C\\uDE3A\\uD83C\\uDE50\\uD83C\\uDE51]\\uFE0F?|[\\u203C\\u2049]\\uFE0F?|[\\u25AA\\u25AB\\u25B6\\u25C0\\u25FB-\\u25FE]\\uFE0F?|[\\u00A9\\u00AE]\\uFE0F?|[\\u2122\\u2139]\\uFE0F?|\\uD83C\\uDC04\\uFE0F?|\\uD83C\\uDCCF\\uFE0F?|[\\u231A\\u231B\\u2328\\u23CF\\u23E9-\\u23F3\\u23F8-\\u23FA]\\uFE0F?", 66);
    private static final String EXTEND_ARROW_SYMBOL = "[\\u2934\\u2935]\\uFE0F?";
    private static final String FACE_SYMBOL = "[\\uD83D\\uDE00-\\uD83D\\uDE4F]";
    private static final String GEOMETRY_SYMBOL = "[\\u25AA\\u25AB\\u25B6\\u25C0\\u25FB-\\u25FE]\\uFE0F?";
    private static final String KEY_CAP_SYMBOL = "[\\u0023\\u002A\\u0030-\\u0039]\\uFE0F?\\u20E3";
    private static final String LATIN_SYMBOL = "[\\u00A9\\u00AE]\\uFE0F?";
    private static final String LETTER_SYMBOL = "[\\u2122\\u2139]\\uFE0F?";
    private static final String MAHJONG_POKER_SYMBOL = "\\uD83C\\uDC04\\uFE0F?|\\uD83C\\uDCCF\\uFE0F?";
    private static final String MAP_SYMBOL = "[\\uD83D\\uDE80-\\uD83D\\uDEFF]";
    private static final String NORMAL_PUNCTUATION_SYMBOL = "[\\u203C\\u2049]\\uFE0F?";
    private static final String OR = "|";
    private static final String OTHER_ARROW_SYMBOL = "[\\u2B05-\\u2B07\\u2B1B\\u2B1C\\u2B50\\u2B55]\\uFE0F?";
    private static final String OTHER_CLOSED_SYMBOL = "[\\uD83C\\uDD70\\uD83C\\uDD71\\uD83C\\uDD7E\\uD83C\\uDD7F\\uD83C\\uDD8E\\uD83C\\uDD91-\\uD83C\\uDD9A]\\uFE0F?";
    private static final String OTHER_SYMBOL = "[\\u2600-\\u26FF]\\uFE0F?";
    private static final String REGIONAL_SYMBOL = "[\\uD83C\\uDDE6-\\uD83C\\uDDFF]{1,2}";
    private static final String TAG = "EmojiNormalize";
    private static final String TECHNOLOGY_SYMBOL = "[\\u231A\\u231B\\u2328\\u23CF\\u23E9-\\u23F3\\u23F8-\\u23FA]\\uFE0F?";

    @Override // com.oplus.dmp.sdk.analyzer.normalize.INormalize
    public String normalize(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.d(TAG, "str is empty", new Object[0]);
            return str;
        }
        Matcher matcher = EMOJI_PATTERN.matcher(str);
        if (matcher.find()) {
            return matcher.replaceAll(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        }
        return str;
    }
}
