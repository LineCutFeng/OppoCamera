package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveSection.kt */
/* loaded from: classes10.dex */
public final class v1e extends Lambda implements Function0<String> {
    final /* synthetic */ w3e $uiBean;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v1e(w3e w3e) {
        super(0);
        this.$uiBean = w3e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onInitDataFinished] uiBean: " + this.$uiBean;
    }
}
