package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IpuBeautyProcessor.kt */
/* loaded from: classes10.dex */
public final class r9b extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $doFaceDetect;
    final /* synthetic */ boolean $shouldCached;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r9b(boolean z, boolean z2) {
        super(0);
        this.$doFaceDetect = z;
        this.$shouldCached = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "addTrackAndClip,doFaceDetect: " + this.$doFaceDetect + ", shouldCached: " + this.$shouldCached;
    }
}
