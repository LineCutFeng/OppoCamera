package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoAutoPlayHelper.kt */
/* loaded from: classes8.dex */
public final class acn extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isVideoAutoPlay;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public acn(boolean z) {
        super(0);
        this.$isVideoAutoPlay = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setAutoPlayToSP] isVideoAutoPlay=" + this.$isVideoAutoPlay;
    }
}
