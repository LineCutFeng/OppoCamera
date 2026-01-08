package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RenderingSystem.kt */
/* loaded from: classes8.dex */
public final class bti extends Lambda implements Function0<String> {
    final /* synthetic */ ra7 $entity;
    final /* synthetic */ b71 $maskAsset;
    final /* synthetic */ w58<?> $maskFrame;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bti(b71 b71, ra7 ra7, w58<?> w58) {
        super(0);
        this.$maskAsset = b71;
        this.$entity = ra7;
        this.$maskFrame = w58;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        b71 b71 = this.$maskAsset;
        String name = this.$entity.getName();
        w58<?> w58 = this.$maskFrame;
        return "[renderEntityMask] No mask provided from " + b71 + ", entity=" + name + ", maskFrame=" + w58 + ". Is allAsset ready?";
    }
}
