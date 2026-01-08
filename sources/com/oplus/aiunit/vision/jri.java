package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RenderHelper.kt */
/* loaded from: classes12.dex */
public final class jri extends Lambda implements Function1<joa, Boolean> {
    public static final jri INSTANCE = new jri();

    public jri() {
        super(1);
    }

    public final Boolean invoke(joa joa) {
        Intrinsics.checkNotNullParameter(joa, "it");
        joa.recycle();
        return Boolean.TRUE;
    }
}
