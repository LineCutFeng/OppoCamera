package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HDFaceScanner.kt */
/* loaded from: classes9.dex */
public final class il9 extends Lambda implements Function0<String> {
    final /* synthetic */ pl9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public il9(pl9 pl9) {
        super(0);
        this.this$0 = pl9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "deltaScan scan greater than max count, max:" + this.this$0.b() + " ,scannedCount:" + this.this$0.f;
    }
}
