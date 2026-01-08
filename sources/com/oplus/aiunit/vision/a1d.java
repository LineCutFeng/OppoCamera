package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MixRetrieverCapturing.kt */
/* loaded from: classes9.dex */
public final class a1d extends Lambda implements Function0<String> {
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a1d(long j) {
        super(0);
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return gg8.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("capture with MeicamVideoThumbnailDecoder fail, return null! cost time:"));
    }
}
