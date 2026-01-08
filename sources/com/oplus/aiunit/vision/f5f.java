package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetScanner.kt */
/* loaded from: classes9.dex */
public final class f5f extends Lambda implements Function0<String> {
    final /* synthetic */ o4f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f5f(o4f o4f) {
        super(0);
        this.this$0 = o4f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.this$0.c, new StringBuilder("prepareScanData,  first time scan , newImages = "));
    }
}
