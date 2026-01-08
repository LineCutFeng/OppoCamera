package com.oplus.aiunit.ocr.client;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrHttpClient.kt */
/* loaded from: classes7.dex */
public final class OcrHttpClient$buildTaskUrlWifi$theOriginal$1 extends Lambda implements Function1<Map.Entry<String, String>, CharSequence> {
    public static final OcrHttpClient$buildTaskUrlWifi$theOriginal$1 INSTANCE = new OcrHttpClient$buildTaskUrlWifi$theOriginal$1();

    public OcrHttpClient$buildTaskUrlWifi$theOriginal$1() {
        super(1);
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: java.lang.Object : ?: CAST (java.lang.Object) (r1v2 java.lang.String)), (wrap: java.lang.Object : ?: CAST (java.lang.Object) (r2v1 java.lang.String))] */
    public final CharSequence invoke(Map.Entry<String, String> entry) {
        Intrinsics.checkNotNullParameter(entry, "it");
        String key = entry.getKey();
        String value = entry.getValue();
        StringBuilder sb = new StringBuilder();
        sb.append((Object) key);
        sb.append((Object) value);
        return sb.toString();
    }
}
