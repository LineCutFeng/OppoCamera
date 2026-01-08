package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HDRVideoTransformOperation.kt */
/* loaded from: classes8.dex */
public final class am9 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isDolbyVideo;
    final /* synthetic */ boolean $isHLGVideo;
    final /* synthetic */ boolean $isNeedTransform;
    final /* synthetic */ boolean $isSpatialAudio;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public am9(boolean z, boolean z2, boolean z3, boolean z4) {
        super(0);
        this.$isNeedTransform = z;
        this.$isHLGVideo = z2;
        this.$isDolbyVideo = z3;
        this.$isSpatialAudio = z4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onRun, isNeedTransform = " + this.$isNeedTransform + ", isHLGVideo=" + this.$isHLGVideo + ", isDolbyVideo=" + this.$isDolbyVideo + ", isSpatialAudio=" + this.$isSpatialAudio;
    }
}
