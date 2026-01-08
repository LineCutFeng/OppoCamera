package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.aiunit.vision.j3a;
import com.oplus.gallery.foundation.opengl.transform.AABBBox;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewAnimationProperties.kt */
/* loaded from: classes9.dex */
public final class ks4 implements j3a<RectF> {

    /* renamed from: a  reason: collision with root package name */
    public final RectF f6448a;
    public final j3a<Matrix> b;

    public ks4(RectF rectF, nc8 nc8) {
        Intrinsics.checkNotNullParameter(rectF, "imageRect");
        Intrinsics.checkNotNullParameter(nc8, "fullTransform");
        this.f6448a = rectF;
        this.b = nc8;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final RectF a() {
        return d(this.b.a());
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final RectF b() {
        return d(this.b.b());
    }

    @Override // com.oplus.aiunit.vision.j3a
    public final boolean c() {
        return j3a.a.a(this);
    }

    public final RectF d(Matrix matrix) {
        AABBBox aABBBox = new AABBBox();
        aABBBox.set(this.f6448a);
        aABBBox.mapByMatrix(matrix);
        RectF outBound = aABBBox.getOutBound();
        Intrinsics.checkNotNullExpressionValue(outBound, "getOutBound(...)");
        return outBound;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final RectF getDefault() {
        return d(this.b.getDefault());
    }
}
