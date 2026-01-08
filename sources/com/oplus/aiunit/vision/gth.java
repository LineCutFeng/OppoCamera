package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewAnimControllerImpl.kt */
/* loaded from: classes11.dex */
public final class gth extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $enabled;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gth(boolean z) {
        super(0);
        this.$enabled = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setGestureEnabled] enabled=" + this.$enabled;
    }
}
