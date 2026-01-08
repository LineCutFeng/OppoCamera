package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SetupSystem.kt */
/* loaded from: classes8.dex */
public final class y3k extends Lambda implements Function0<String> {
    final /* synthetic */ int $assetGainmapChannelCount;
    final /* synthetic */ boolean $hasImageHdrAsset;
    final /* synthetic */ int $hdrGainmapChannelCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y3k(int i, boolean z, int i2) {
        super(0);
        this.$hdrGainmapChannelCount = i;
        this.$hasImageHdrAsset = z;
        this.$assetGainmapChannelCount = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        int i = this.$hdrGainmapChannelCount;
        boolean z = this.$hasImageHdrAsset;
        int i2 = this.$assetGainmapChannelCount;
        return "[::hdrGainmapChannelCount] hdrGainmapChannelCount=" + i + ", hasImageHdrAsset=" + z + ", assetGainmapChannelCount=" + i2;
    }
}
