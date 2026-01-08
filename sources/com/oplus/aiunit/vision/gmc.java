package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaPlayerFactory.kt */
/* loaded from: classes8.dex */
public final class gmc extends Lambda implements Function0<String> {
    final /* synthetic */ long $it;
    final /* synthetic */ uvb $this_loadOlivePhotoVideoRangeInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gmc(uvb uvb, long j) {
        super(0);
        this.$this_loadOlivePhotoVideoRangeInfo = uvb;
        this.$it = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[loadOlivePhotoVideoRangeInfo] id = ");
        sb.append(this.$this_loadOlivePhotoVideoRangeInfo.f);
        sb.append(",  cost = ");
        return tmc.a(sb, this.$it, "ms");
    }
}
