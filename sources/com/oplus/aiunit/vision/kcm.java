package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineModule.kt */
/* loaded from: classes10.dex */
public final class kcm extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isImmersivePresentation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kcm(boolean z) {
        super(0);
        this.$isImmersivePresentation = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isImmersivePresentation=" + this.$isImmersivePresentation;
    }
}
