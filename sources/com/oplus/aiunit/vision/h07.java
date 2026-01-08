package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Size;
import com.oplus.tblplayer.processor.CropEffect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EffectFactory.kt */
/* loaded from: classes8.dex */
public final class h07 extends Lambda implements Function0<String> {
    final /* synthetic */ CropEffect $effect;
    final /* synthetic */ Rect $scaledCropRect;
    final /* synthetic */ Size $scaledVideoSize;
    final /* synthetic */ k07 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h07(CropEffect cropEffect, Size size, k07 k07, Rect rect) {
        super(0);
        this.$effect = cropEffect;
        this.$scaledVideoSize = size;
        this.this$0 = k07;
        this.$scaledCropRect = rect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createCoordinator] create effect : " + this.$effect + " , videoSize : " + this.$scaledVideoSize + " , videoRotation : " + this.this$0.d + " , cropRect : " + this.$scaledCropRect;
    }
}
