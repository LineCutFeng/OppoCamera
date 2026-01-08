package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetsPrebuildViewModel.kt */
/* loaded from: classes8.dex */
public final class p81 extends Lambda implements Function0<String> {
    final /* synthetic */ h3b $bestResolution;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ h3b $oldResolution;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p81(h3b h3b, h3b h3b2, qlc qlc) {
        super(0);
        this.$oldResolution = h3b;
        this.$bestResolution = h3b2;
        this.$mediaItem = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[downsampleImageForPopout]:oldResolution = " + this.$oldResolution + " , bestResolution = " + this.$bestResolution + " , mimeType = " + this.$mediaItem.H();
    }
}
