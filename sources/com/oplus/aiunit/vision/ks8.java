package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryScanProgressCollector.kt */
/* loaded from: classes9.dex */
public final class ks8 extends Lambda implements Function0<String> {
    final /* synthetic */ int $progress;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ks8(int i) {
        super(0);
        this.$progress = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "checkAndNotifyTotalProgress, progress:" + this.$progress;
    }
}
