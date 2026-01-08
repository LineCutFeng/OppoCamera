package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: OPCloudMediaDataHelper.kt */
/* loaded from: classes8.dex */
public final class erd extends Lambda implements Function1<String, Boolean> {
    public static final erd INSTANCE = new erd();

    public erd() {
        super(1);
    }

    public final Boolean invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "e");
        return Boolean.valueOf(StringsKt.isBlank(str));
    }
}
