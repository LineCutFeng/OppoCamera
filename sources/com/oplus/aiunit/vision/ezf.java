package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class ezf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isContentReady;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ezf(boolean z) {
        super(0);
        this.$isContentReady = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[photoRenderingStatusListener] isContentReady:" + this.$isContentReady;
    }
}
