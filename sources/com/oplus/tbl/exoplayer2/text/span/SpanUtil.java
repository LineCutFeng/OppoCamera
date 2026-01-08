package com.oplus.tbl.exoplayer2.text.span;

import android.text.Spannable;

/* loaded from: classes11.dex */
public final class SpanUtil {
    private SpanUtil() {
    }

    public static void addOrReplaceSpan(Spannable spannable, Object obj, int i, int i2, int i3) {
        Object[] spans = spannable.getSpans(i, i2, obj.getClass());
        for (Object obj2 : spans) {
            if (spannable.getSpanStart(obj2) == i && spannable.getSpanEnd(obj2) == i2 && spannable.getSpanFlags(obj2) == i3) {
                spannable.removeSpan(obj2);
            }
        }
        spannable.setSpan(obj, i, i2, i3);
    }
}
