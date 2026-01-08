package com.oplus.aiunit.ocr.client;

import com.platform.usercenter.network.header.UCHeaderHelperV2;
import java.net.URLEncoder;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrHttpClient.kt */
/* loaded from: classes7.dex */
public final class OcrHttpClient$buildTaskUrlWifi$queryString$1 extends Lambda implements Function1<Map.Entry<String, String>, CharSequence> {
    public static final OcrHttpClient$buildTaskUrlWifi$queryString$1 INSTANCE = new OcrHttpClient$buildTaskUrlWifi$queryString$1();

    public OcrHttpClient$buildTaskUrlWifi$queryString$1() {
        super(1);
    }

    public final CharSequence invoke(Map.Entry<String, String> entry) {
        Intrinsics.checkNotNullParameter(entry, "it");
        String key = entry.getKey();
        String encode = URLEncoder.encode(entry.getValue(), UCHeaderHelperV2.UTF_8);
        return ((Object) key) + "=" + encode;
    }
}
