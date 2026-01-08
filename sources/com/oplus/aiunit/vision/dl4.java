package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ColorSpaceRenderer.kt */
/* loaded from: classes.dex */
public final class dl4 extends Lambda implements Function1<joa, Boolean> {
    public static final dl4 INSTANCE = new dl4();

    public dl4() {
        super(1);
    }

    public final Boolean invoke(joa joa) {
        Intrinsics.checkNotNullParameter(joa, "it");
        joa.a();
        return Boolean.TRUE;
    }
}
