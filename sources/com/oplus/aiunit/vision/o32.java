package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BitmapDecodeErrorUtils.kt */
/* loaded from: classes9.dex */
public final class o32 extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o32(Throwable th) {
        super(0);
        this.$e = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "Failed to invoke getIncompleteFlag " + this.$e;
    }
}
