package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.util.Size;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoWatermarkEditorImpl.kt */
/* loaded from: classes10.dex */
public final class rkn extends Lambda implements Function0<String> {
    final /* synthetic */ dcn $clip;
    final /* synthetic */ Size $clipSize;
    final /* synthetic */ RectF $displayRect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rkn(dcn dcn, Size size, RectF rectF) {
        super(0);
        this.$clip = dcn;
        this.$clipSize = size;
        this.$displayRect = rectF;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[cropVideoClip] clipType=" + this.$clip.b + ", size=" + this.$clipSize + ", rect=" + this.$displayRect;
    }
}
