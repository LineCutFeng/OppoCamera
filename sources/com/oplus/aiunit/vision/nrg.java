package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class nrg extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isAnyTypeHdrVideo;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nrg(boolean z, long j) {
        super(0);
        this.$isAnyTypeHdrVideo = z;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<checkVideoPlaySmoothly> isAnyTypeHdrVideo=");
        sb.append(this.$isAnyTypeHdrVideo);
        sb.append(" costTime=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, " ms");
    }
}
