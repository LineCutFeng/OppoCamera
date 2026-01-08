package com.oplus.aiunit.vision;

import androidx.graphics.surface.SurfaceControlCompat;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxSurfaceCtrlFboRenderer.kt */
/* loaded from: classes8.dex */
public final class bk9 extends Lambda implements Function0<String> {
    final /* synthetic */ int $height;
    final /* synthetic */ int $targetFormat;
    final /* synthetic */ int $width;
    final /* synthetic */ ak9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bk9(int i, int i2, int i3, ak9 ak9) {
        super(0);
        this.$targetFormat = i;
        this.$width = i2;
        this.$height = i3;
        this.this$0 = ak9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        int i = this.$targetFormat;
        int i2 = this.$width;
        int i3 = this.$height;
        ak9 ak9 = this.this$0;
        zi9 zi9 = ak9.i;
        SurfaceControlCompat surfaceControlCompat = ak9.j;
        StringBuilder a2 = bl2.a("[createSurfaceCtrl] format=", i, ", width=", i2, ", height=");
        a2.append(i3);
        a2.append(", frameBufferPool=");
        a2.append(zi9);
        a2.append(", surfaceControl=");
        a2.append(surfaceControlCompat);
        return a2.toString();
    }
}
