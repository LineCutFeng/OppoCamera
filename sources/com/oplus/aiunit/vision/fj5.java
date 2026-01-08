package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DiffStage.kt */
/* loaded from: classes9.dex */
public final class fj5 extends Lambda implements Function1<ki5, CharSequence> {
    public static final fj5 INSTANCE = new fj5();

    public fj5() {
        super(1);
    }

    public final CharSequence invoke(ki5 ki5) {
        Intrinsics.checkNotNullParameter(ki5, "it");
        return ki5.toString();
    }
}
