package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlProgram.kt */
/* loaded from: classes12.dex */
public class f5n extends s4k {
    public final u4k b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f5n(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "name");
        this.b = new u4k(1, str);
    }

    @Override // com.oplus.aiunit.vision.s4k
    public final u4k a() {
        return this.b;
    }
}
