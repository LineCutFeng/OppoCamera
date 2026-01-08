package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveThumbnailBitmapLoader.kt */
/* loaded from: classes10.dex */
public final class mqd extends Lambda implements Function0<String> {
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mqd(long j) {
        super(0);
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lh0.a(System.currentTimeMillis(), this.$time, new StringBuilder("[getFrameBitmapByTimeFromOliveVideo] costTime = "), " ms");
    }
}
