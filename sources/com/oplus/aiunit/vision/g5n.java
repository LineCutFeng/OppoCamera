package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlProgram.kt */
/* loaded from: classes9.dex */
public class g5n extends t4k {
    public final v4k b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g5n(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "name");
        this.b = new v4k(1, str);
    }

    @Override // com.oplus.aiunit.vision.t4k
    public final v4k a() {
        return this.b;
    }
}
