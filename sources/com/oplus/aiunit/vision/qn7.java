package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FaceDetector.kt */
/* loaded from: classes9.dex */
public final class qn7 extends Lambda implements Function0<String> {
    final /* synthetic */ int $resultCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qn7(int i) {
        super(0);
        this.$resultCode = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "detectRect: result = " + this.$resultCode;
    }
}
