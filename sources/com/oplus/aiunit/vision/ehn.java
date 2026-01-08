package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoParser.kt */
/* loaded from: classes11.dex */
public final class ehn extends Lambda implements Function0<String> {
    final /* synthetic */ long $time;
    final /* synthetic */ int $videoType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ehn(int i, long j) {
        super(0);
        this.$videoType = i;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[parseAndCheckVideoType] success, videoType: ");
        sb.append(this.$videoType);
        sb.append(", time: ");
        long j = this.$time;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
