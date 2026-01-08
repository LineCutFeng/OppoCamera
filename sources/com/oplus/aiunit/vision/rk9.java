package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxTextureWorkerImpl.kt */
/* loaded from: classes8.dex */
public final class rk9 extends Lambda implements Function0<String> {
    final /* synthetic */ vyl $texture;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rk9(vyl vyl) {
        super(0);
        this.$texture = vyl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        vyl vyl = this.$texture;
        return "[fetchTexture] failed to convert " + vyl + " to bitmap, because failed to create fbo";
    }
}
