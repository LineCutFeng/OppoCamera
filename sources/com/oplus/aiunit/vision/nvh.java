package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewVM.kt */
/* loaded from: classes10.dex */
public final class nvh extends Lambda implements Function0<String> {
    final /* synthetic */ ioa $texture;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nvh(ioa ioa) {
        super(0);
        this.$texture = ioa;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onMainTextChanged setPreTexture=" + this.$texture;
    }
}
