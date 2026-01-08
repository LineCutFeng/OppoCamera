package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class lhf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isChainFromCamera;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lhf(boolean z) {
        super(0);
        this.$isChainFromCamera = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyScreenBrightenUniformity] shouldEnable=isChainFromCamera=" + this.$isChainFromCamera;
    }
}
