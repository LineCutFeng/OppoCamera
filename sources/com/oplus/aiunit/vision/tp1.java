package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseFrame.kt */
/* loaded from: classes9.dex */
public final class tp1 extends Lambda implements Function1<String, CharSequence> {
    public static final tp1 INSTANCE = new tp1();

    public tp1() {
        super(1);
    }

    public final CharSequence invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return str;
    }
}
