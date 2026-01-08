package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DoodleVM.kt */
/* loaded from: classes10.dex */
public final class es5 extends Lambda implements Function0<String> {
    final /* synthetic */ r52 $overlayTexture;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public es5(r52 r52) {
        super(0);
        this.$overlayTexture = r52;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyGenerateImageSuccess] overlayTexture=" + this.$overlayTexture;
    }
}
