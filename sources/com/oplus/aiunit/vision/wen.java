package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsVideoResolution;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEngine.kt */
/* loaded from: classes10.dex */
public final class wen extends Lambda implements Function0<String> {
    final /* synthetic */ NvsVideoResolution $videoResolution;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wen(NvsVideoResolution nvsVideoResolution) {
        super(0);
        this.$videoResolution = nvsVideoResolution;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "buildTimeline, videoRes=" + this.$videoResolution.imageWidth + 'x' + this.$videoResolution.imageHeight;
    }
}
