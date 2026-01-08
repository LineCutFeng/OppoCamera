package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Size;
import com.oplus.tblplayer.processor.CropEffect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EffectFactory.kt */
/* loaded from: classes8.dex */
public final class jy4 extends Lambda implements Function0<String> {
    final /* synthetic */ CropEffect $effect;
    final /* synthetic */ Rect $scaledCropRect;
    final /* synthetic */ Size $scaledVideoSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jy4(CropEffect cropEffect, Size size, Rect rect) {
        super(0);
        this.$effect = cropEffect;
        this.$scaledVideoSize = size;
        this.$scaledCropRect = rect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createCoordinator] create effect : " + this.$effect + " , videoSize : " + this.$scaledVideoSize + " , cropRect : " + this.$scaledCropRect;
    }
}
