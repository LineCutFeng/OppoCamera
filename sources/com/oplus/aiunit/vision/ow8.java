package com.oplus.aiunit.vision;

import kotlin.io.encoding.Base64;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: GeoInfoEncryptUtil.kt */
/* loaded from: classes8.dex */
public final class ow8 {
    @JvmStatic
    public static final String a(String str) {
        Intrinsics.checkNotNullParameter(str, "addressInfo");
        Base64.Default r1 = Base64.Default;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return Base64.encode$default(r1, bytes, 0, 0, 6, null);
    }
}
