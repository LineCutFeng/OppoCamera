package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SqlGenerator.kt */
/* loaded from: classes7.dex */
public final class y4l extends Lambda implements Function1<String, CharSequence> {
    public static final y4l INSTANCE = new y4l();

    public y4l() {
        super(1);
    }

    public final CharSequence invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return "c3content LIKE '%" + str + "%'";
    }
}
