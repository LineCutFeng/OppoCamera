package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DBCoverUtils.kt */
/* loaded from: classes8.dex */
public final class f25 extends Lambda implements Function0<String> {
    final /* synthetic */ long $moveHomeLastTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f25(long j) {
        super(0);
        this.$moveHomeLastTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[saveAlbumCoverInfoToDB] is move home scene. moveHomeLastTime:" + this.$moveHomeLastTime;
    }
}
