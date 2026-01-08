package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoToOcrScannerOperation.kt */
/* loaded from: classes8.dex */
public final class a1h extends Lambda implements Function0<String> {
    final /* synthetic */ int $errCode;
    final /* synthetic */ boolean $success;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a1h(boolean z, int i) {
        super(0);
        this.$success = z;
        this.$errCode = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onFinished, success=" + this.$success + ", errCode=" + this.$errCode;
    }
}
