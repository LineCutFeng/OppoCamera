package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class i5e extends Lambda implements Function0<String> {
    final /* synthetic */ w3e $bean;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i5e(w3e w3e) {
        super(0);
        this.$bean = w3e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyOliveExportImage], exportImage time:" + this.$bean.f + ", OliveUiBean = " + this.$bean;
    }
}
