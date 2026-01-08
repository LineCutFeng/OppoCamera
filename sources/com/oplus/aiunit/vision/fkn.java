package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: VideoTypeUtils.kt */
/* loaded from: classes11.dex */
public final class fkn extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.BooleanRef $isHlgVideo;
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fkn(Ref.BooleanRef booleanRef, long j) {
        super(0);
        this.$isHlgVideo = booleanRef;
        this.$start = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[isHlgVideo] isHlgVideo: ");
        sb.append(this.$isHlgVideo.element);
        sb.append(", cost time: ");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
