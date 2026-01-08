package com.oplus.vfxsdk.common;

import com.oplus.aiunit.vision.oca;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: Animator.kt */
/* loaded from: classes4.dex */
public final class c extends Lambda implements Function1<oca, Float> {
    public static final c INSTANCE = new c();

    public c() {
        super(1);
    }

    public final Float invoke(oca oca) {
        Intrinsics.checkNotNullParameter(oca, "it");
        return Float.valueOf(oca.getTime());
    }
}
