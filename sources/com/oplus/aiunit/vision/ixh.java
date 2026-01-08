package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyPersonalInfoHelper.kt */
/* loaded from: classes9.dex */
public final class ixh extends Lambda implements Function1<String, String> {
    public static final ixh INSTANCE = new ixh();

    public ixh() {
        super(1);
    }

    public final String invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        return xwh.f12304a.a(str);
    }
}
