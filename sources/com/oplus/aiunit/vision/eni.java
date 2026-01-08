package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.util.Size;
import com.oplus.aiunit.vision.mx0;
import com.oplus.gallery.foundation.opengl.transform.CompoundMatrixProxy;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Vector;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegionClipAnimator.kt */
/* loaded from: classes9.dex */
public final class eni extends hpm<float[]> {
    public final vpm x;
    public final RectF y;
    public final String z = "RegionClipAnimator";
    public final float[] A = new float[16];
    public final float[] B = new float[16];

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eni(mx0.v vVar, RectF rectF) {
        super(vVar);
        Intrinsics.checkNotNullParameter(vVar, "constraint");
        Intrinsics.checkNotNullParameter(rectF, "defaultClipRect");
        this.x = vVar;
        this.y = rectF;
    }

    @Override // com.oplus.aiunit.vision.hpm
    public final String g() {
        return this.z;
    }

    @Override // com.oplus.aiunit.vision.hpm
    public final void l() {
        System.arraycopy(b(this.c), 0, this.A, 0, 16);
    }

    @Override // com.oplus.aiunit.vision.hpm
    public final void m() {
        System.arraycopy(b(this.d), 0, this.B, 0, 16);
    }

    /* renamed from: u */
    public final float[] b(CompoundMatrixProxy compoundMatrixProxy) {
        Intrinsics.checkNotNullParameter(compoundMatrixProxy, "transformMatrix");
        Matrix obtain = Matrix.obtain();
        compoundMatrixProxy.invert(obtain);
        Size contentSize = this.x.getContentSize();
        Intrinsics.checkNotNull(obtain);
        float width = (float) contentSize.getWidth();
        float height = (float) contentSize.getHeight();
        float[] fArr = new float[16];
        if (height <= 0.0f || width <= 0.0f) {
            kg8.o("RegionClipAnimator", "[calculateClipPoints] image size must large than 0", null);
        } else {
            RectF rectF = this.y;
            Vector vector = new Vector(rectF.left, rectF.top, 0.0f, 1);
            Vector vector2 = new Vector(rectF.left, rectF.bottom, 0.0f, 1);
            Vector vector3 = new Vector(rectF.right, rectF.top, 0.0f, 1);
            Vector vector4 = new Vector(rectF.right, rectF.bottom, 0.0f, 1);
            obtain.mapVector(vector);
            obtain.mapVector(vector2);
            obtain.mapVector(vector3);
            obtain.mapVector(vector4);
            fArr[0] = vector.getX() / width;
            fArr[1] = vector.getY() / height;
            fArr[4] = vector2.getX() / width;
            fArr[5] = vector2.getY() / height;
            fArr[8] = vector4.getX() / width;
            fArr[9] = vector4.getY() / height;
            fArr[12] = vector3.getX() / width;
            fArr[13] = vector3.getY() / height;
        }
        obtain.recycle();
        return fArr;
    }
}
