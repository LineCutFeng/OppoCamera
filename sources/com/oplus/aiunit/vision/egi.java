package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RealTexture.kt */
/* loaded from: classes9.dex */
public final class egi extends Lambda implements Function1<ovl, fgi> {
    public static final egi INSTANCE = new egi();

    public egi() {
        super(1);
    }

    public final fgi invoke(ovl ovl) {
        Intrinsics.checkNotNullParameter(ovl, "it");
        return new fgi(ovl);
    }
}
