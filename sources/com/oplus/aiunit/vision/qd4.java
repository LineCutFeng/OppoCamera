package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutGuideActivity.kt */
/* loaded from: classes8.dex */
public final class qd4 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isMiddleAndLargeScreen;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qd4(boolean z) {
        super(0);
        this.$isMiddleAndLargeScreen = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateRequestedOrientation]: " + this.$isMiddleAndLargeScreen;
    }
}
