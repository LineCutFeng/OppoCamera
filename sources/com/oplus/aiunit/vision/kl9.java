package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HDFaceScanner.kt */
/* loaded from: classes9.dex */
public final class kl9 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $result;
    final /* synthetic */ pl9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kl9(pl9 pl9, boolean z) {
        super(0);
        this.this$0 = pl9;
        this.$result = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "engineInit, currentVersion: " + this.this$0.c + ", updateSuccess: " + this.this$0.d + ", result: " + this.$result;
    }
}
