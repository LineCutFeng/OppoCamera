package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveThumbnailBitmapLoader.kt */
/* loaded from: classes10.dex */
public final class lqd extends Lambda implements Function0<String> {
    final /* synthetic */ int $targetSize;
    final /* synthetic */ long $timeUs;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lqd(long j, int i) {
        super(0);
        this.$timeUs = j;
        this.$targetSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getFrameBitmapByTimeFromOliveVideo] timeUS=" + this.$timeUs + " targetSize=" + this.$targetSize;
    }
}
