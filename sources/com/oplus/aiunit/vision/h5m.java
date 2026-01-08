package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailDrawable.kt */
/* loaded from: classes10.dex */
public final class h5m extends Lambda implements Function0<String> {
    final /* synthetic */ int $boundsHeight;
    final /* synthetic */ int $boundsWidth;
    final /* synthetic */ int $contentHeight;
    final /* synthetic */ int $contentWidth;
    final /* synthetic */ int $rotation;
    final /* synthetic */ float $scale;
    final /* synthetic */ float $translateX;
    final /* synthetic */ float $translateY;
    final /* synthetic */ f5m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h5m(f5m f5m, int i, float f, int i2, int i3, int i4, int i5, float f2, float f3) {
        super(0);
        this.this$0 = f5m;
        this.$rotation = i;
        this.$scale = f;
        this.$boundsWidth = i2;
        this.$boundsHeight = i3;
        this.$contentWidth = i4;
        this.$contentHeight = i5;
        this.$translateX = f2;
        this.$translateY = f3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateTransformData] this=" + this.this$0 + " rotation.toFloat()=" + ((float) this.$rotation) + " scale=" + this.$scale + " boundsWidth=" + this.$boundsWidth + " boundsHeight=" + this.$boundsHeight + " contentWidth=" + this.$contentWidth + " contentHeight=" + this.$contentHeight + " translateX=" + this.$translateX + " translateY=" + this.$translateY;
    }
}
