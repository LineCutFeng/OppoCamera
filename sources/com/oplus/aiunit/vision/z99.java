package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class z99 extends Lambda implements Function0<String> {
    final /* synthetic */ int $i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z99(int i) {
        super(0);
        this.$i = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("[extraFramePreHandle] extraFrame faceDetect failed!, frameIndex="), this.$i, ". faceCluster will fail!");
    }
}
