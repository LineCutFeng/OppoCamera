package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.util.Size;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoWatermarkEditorImpl.kt */
/* loaded from: classes10.dex */
public final class tkn extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $shouldCropDeviation;
    final /* synthetic */ Size $sourceVideoSize;
    final /* synthetic */ RectF $videoDisplayRect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tkn(Size size, RectF rectF, boolean z) {
        super(0);
        this.$sourceVideoSize = size;
        this.$videoDisplayRect = rectF;
        this.$shouldCropDeviation = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "cropVideoTrack, sourceVideoSize=" + this.$sourceVideoSize + ", videoDisplayRect=" + this.$videoDisplayRect + ", shouldCropDeviation=" + this.$shouldCropDeviation;
    }
}
