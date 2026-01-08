package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.aiunit.vision.j3a;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewAnimationProperties.kt */
/* loaded from: classes9.dex */
public final class nc8 implements j3a<Matrix> {

    /* renamed from: a  reason: collision with root package name */
    public final j3a<Matrix> f7533a;
    public final RectF b;
    public final RectF c;

    public nc8(qt4 qt4, RectF rectF, RectF rectF2) {
        Intrinsics.checkNotNullParameter(qt4, "contentTransform");
        Intrinsics.checkNotNullParameter(rectF, "fullContentVisibleRect");
        Intrinsics.checkNotNullParameter(rectF2, "imageRect");
        this.f7533a = qt4;
        this.b = rectF;
        this.c = rectF2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final Matrix a() {
        return d(this.f7533a.a());
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final Matrix b() {
        return d(this.f7533a.b());
    }

    @Override // com.oplus.aiunit.vision.j3a
    public final boolean c() {
        return j3a.a.a(this);
    }

    public final Matrix d(Matrix matrix) {
        RectF rectF = this.c;
        float width = rectF.width();
        float height = rectF.height();
        RectF rectF2 = this.b;
        float j = oya.j(width, height, rectF2.width(), rectF2.height(), 2);
        Matrix obtain = Matrix.obtain();
        obtain.set(matrix);
        obtain.scale(j, j, j);
        Intrinsics.checkNotNull(obtain);
        return obtain;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final Matrix getDefault() {
        return d(this.f7533a.getDefault());
    }
}
