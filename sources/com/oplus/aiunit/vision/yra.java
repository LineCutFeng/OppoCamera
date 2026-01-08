package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageContentPass.kt */
/* loaded from: classes8.dex */
public final class yra extends Lambda implements Function0<String> {
    final /* synthetic */ vyl $imageTex;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yra(vyl vyl) {
        super(0);
        this.$imageTex = vyl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        vyl vyl = this.$imageTex;
        return "[onCheckRenderNecessary] ignore, invalid mask texture, imageTex=" + vyl;
    }
}
