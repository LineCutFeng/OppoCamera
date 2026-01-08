package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: StagingManager.kt */
/* loaded from: classes8.dex */
public final class f6l extends b16 {
    public final n6l b;
    public final String c = "staging";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f6l(y06 y06, n6l n6l) {
        super(y06);
        Intrinsics.checkNotNullParameter(y06, "context");
        Intrinsics.checkNotNullParameter(n6l, "stagingScheduler");
        this.b = n6l;
    }

    @Override // com.oplus.aiunit.vision.wol
    public final String getName() {
        return this.c;
    }
}
