package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: PoiConfigFileParser.kt */
/* loaded from: classes8.dex */
public final class jfh extends Lambda implements Function1<String, Boolean> {
    public static final jfh INSTANCE = new jfh();

    public jfh() {
        super(1);
    }

    public final Boolean invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Boolean.valueOf(StringsKt__StringsJVMKt.startsWith$default(str, "//", false, 2, null));
    }
}
