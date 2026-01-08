package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MaskContentPass.kt */
/* loaded from: classes8.dex */
public final class cac extends Lambda implements Function0<String> {
    final /* synthetic */ vyl $maskTex;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cac(vyl vyl) {
        super(0);
        this.$maskTex = vyl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        vyl vyl = this.$maskTex;
        return "[onCheckRenderNecessary] ignore, invalid mask texture, maskTex=" + vyl;
    }
}
