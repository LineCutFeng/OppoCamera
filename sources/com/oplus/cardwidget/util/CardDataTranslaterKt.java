package com.oplus.cardwidget.util;

import com.oplus.aiunit.vision.vp1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.Typography;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u001a \u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0000\u001a\n\u0010\b\u001a\u00020\u0005*\u00020\u0001\u001a\n\u0010\t\u001a\u00020\u0005*\u00020\u0001\u001a\n\u0010\n\u001a\u00020\u0005*\u00020\u0001\u001a\f\u0010\u000b\u001a\u00020\u0005*\u00020\u0001H\u0000\u001a\u000e\u0010\f\u001a\u0004\u0018\u00010\u0001*\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"CARDTYPE_SPLIT", "", "CARD_PREFIX", "getWidgetId", "cardType", "", "cardId", "hostId", "getCardId", "getCardType", "getHostId", "getIdByWidgetCode", "getWidgetIdByObserver", "com.oplus.card.widget.cardwidget"}, k = 2, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class CardDataTranslaterKt {
    private static final String CARDTYPE_SPLIT = "&";
    private static final String CARD_PREFIX = "card:";

    public static final int getCardId(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return Integer.parseInt((String) StringsKt__StringsKt.split$default(str, new String[]{"&"}, false, 0, 6, (Object) null).get(1));
        } catch (Throwable th) {
            Throwable c = vp1.c(th);
            if (c != null) {
                Logger.INSTANCE.e("", Intrinsics.stringPlus("getCardId has error ", c.getMessage()));
            }
            return 0;
        }
    }

    public static final int getCardType(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return Integer.parseInt((String) StringsKt__StringsKt.split$default(str, new String[]{"&"}, false, 0, 6, (Object) null).get(0));
        } catch (Throwable th) {
            Throwable c = vp1.c(th);
            if (c != null) {
                Logger.INSTANCE.e("", Intrinsics.stringPlus("getCardType has error ", c.getMessage()));
            }
            return 0;
        }
    }

    public static final int getHostId(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return Integer.parseInt((String) StringsKt__StringsKt.split$default(str, new String[]{"&"}, false, 0, 6, (Object) null).get(2));
        } catch (Throwable th) {
            Throwable c = vp1.c(th);
            if (c != null) {
                Logger.INSTANCE.e("", Intrinsics.stringPlus("getHostId has error ", c.getMessage()));
            }
            return 0;
        }
    }

    public static final int getIdByWidgetCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return Integer.parseInt(StringsKt__StringsJVMKt.replace$default(str, "&", "", false, 4, (Object) null));
        } catch (Throwable th) {
            Throwable c = vp1.c(th);
            if (c == null) {
                return 0;
            }
            Logger.INSTANCE.e("", Intrinsics.stringPlus("get id by widget code has error ", c.getMessage()));
            return 0;
        }
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r1v0 int), (wrap: char : ?: SGET   kotlin.text.Typography.amp char), (r2v0 int), (wrap: char : ?: SGET   kotlin.text.Typography.amp char), (r3v0 int)] */
    public static final String getWidgetId(int i, int i2, int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(Typography.amp);
        sb.append(i2);
        sb.append(Typography.amp);
        sb.append(i3);
        return sb.toString();
    }

    public static final String getWidgetIdByObserver(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() <= 5) {
            return null;
        }
        String substring = str.substring(5);
        Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.String).substring(startIndex)");
        return substring;
    }
}
