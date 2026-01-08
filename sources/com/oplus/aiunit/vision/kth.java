package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewAnimControllerImpl.kt */
/* loaded from: classes11.dex */
public final class kth extends Lambda implements Function0<String> {
    final /* synthetic */ AxisAngleTransform $axisAngleTransform;
    final /* synthetic */ PointF $cropCenter;
    final /* synthetic */ float[] $matrix;
    final /* synthetic */ boolean $withAnimation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kth(boolean z, AxisAngleTransform axisAngleTransform, PointF pointF, float[] fArr) {
        super(0);
        this.$withAnimation = z;
        this.$axisAngleTransform = axisAngleTransform;
        this.$cropCenter = pointF;
        this.$matrix = fArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateContentTransformWithStartingIdentity] withAnimation=" + this.$withAnimation + " mirrorAxis=" + this.$axisAngleTransform + " cropCenter=" + this.$cropCenter + "\nmatrix=\n" + ehc.d(this.$matrix);
    }
}
