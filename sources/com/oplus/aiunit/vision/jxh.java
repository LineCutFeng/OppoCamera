package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyPersonalInfoHelper.kt */
/* loaded from: classes9.dex */
public final class jxh extends Lambda implements Function1<String, String> {
    public static final jxh INSTANCE = new jxh();

    public jxh() {
        super(1);
    }

    public final String invoke(String str) {
        String a2;
        Intrinsics.checkNotNullParameter(str, "value");
        synchronized (b6f.c) {
            b6f.d = null;
            b6f.e = 1;
            a2 = b6f.b.a(str);
            b6f.d = null;
            b6f.e = null;
        }
        return a2 == null ? str : a2;
    }
}
