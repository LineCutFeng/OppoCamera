package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTransformEditorImpl.kt */
/* loaded from: classes10.dex */
public final class wjn extends Lambda implements Function0<String> {
    final /* synthetic */ dcn $clip;
    final /* synthetic */ float $deltaScale;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wjn(dcn dcn, float f) {
        super(0);
        this.$clip = dcn;
        this.$deltaScale = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "setClipTransformEffect, clipSize=" + this.$clip.e + ", deltaScale=" + this.$deltaScale;
    }
}
