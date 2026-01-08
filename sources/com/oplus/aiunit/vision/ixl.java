package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextOcrFuncFactory.kt */
/* loaded from: classes8.dex */
public final class ixl extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isSupport;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ixl(boolean z) {
        super(0);
        this.$isSupport = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isSupportEnhanceText, state:" + this.$isSupport;
    }
}
