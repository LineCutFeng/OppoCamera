package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoClipUtils.kt */
/* loaded from: classes11.dex */
public final class gcn extends Lambda implements Function0<String> {
    final /* synthetic */ Size $croppedSize;
    final /* synthetic */ float $scale;
    final /* synthetic */ Size $timelineSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gcn(float f, Size size, Size size2) {
        super(0);
        this.$scale = f;
        this.$timelineSize = size;
        this.$croppedSize = size2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[scaleToFitCenterAllVideoClips] scale: " + this.$scale + " timelineSize: " + this.$timelineSize + " croppedSize: " + this.$croppedSize;
    }
}
