package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicSensitiveDetector.kt */
/* loaded from: classes10.dex */
public final class x5d extends Lambda implements Function0<String> {
    final /* synthetic */ w5d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x5d(w5d w5d) {
        super(0);
        this.this$0 = w5d;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[download] not NeedDownload status, sensitiveDetection=" + this.this$0.f;
    }
}
