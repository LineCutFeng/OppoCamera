package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaceScanAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class po7 extends fl implements faa {
    public final po7 b = this;

    @Override // com.oplus.aiunit.vision.faa
    public final gp7 B2() {
        return new gp7();
    }

    @Override // com.oplus.aiunit.vision.faa
    public final rn7 D6() {
        return new rn7();
    }

    @Override // com.oplus.aiunit.vision.faa
    public final x15 Y1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new x15(context, U0());
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.b;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
