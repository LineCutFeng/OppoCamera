package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoWatermarkEditorImpl.kt */
/* loaded from: classes10.dex */
public final class ukn extends Lambda implements Function0<String> {
    final /* synthetic */ dcn $clip;
    final /* synthetic */ float $scale;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ukn(float f, dcn dcn) {
        super(0);
        this.$scale = f;
        this.$clip = dcn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "cropVideoTrack, scale=" + this.$scale + ", clipSize=" + this.$clip.e;
    }
}
