package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeUtils.kt */
/* loaded from: classes10.dex */
public final class q6 extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $error;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q6(Throwable th) {
        super(0);
        this.$error = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "cropBitmapFromView failed: " + this.$error;
    }
}
