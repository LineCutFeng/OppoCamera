package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIGraffitiUiBean.kt */
/* loaded from: classes10.dex */
public final class ere {

    /* renamed from: a  reason: collision with root package name */
    public float[] f3816a;
    public Float b;
    public Float c;
    public Float d;
    public boolean e;
    public boolean f;
    public Matrix g;

    public ere() {
        this(false, false, null, 127);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ere)) {
            return false;
        }
        ere ere = (ere) obj;
        if (Intrinsics.areEqual(this.f3816a, ere.f3816a) && Intrinsics.areEqual((Object) this.b, (Object) ere.b) && Intrinsics.areEqual((Object) this.c, (Object) ere.c) && Intrinsics.areEqual((Object) this.d, (Object) ere.d) && this.e == ere.e && this.f == ere.f && Intrinsics.areEqual(this.g, ere.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int hashCode = Arrays.hashCode(this.f3816a) * 31;
        Float f = this.b;
        int i4 = 0;
        if (f == null) {
            i = 0;
        } else {
            i = f.hashCode();
        }
        int i5 = (hashCode + i) * 31;
        Float f2 = this.c;
        if (f2 == null) {
            i2 = 0;
        } else {
            i2 = f2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        Float f3 = this.d;
        if (f3 == null) {
            i3 = 0;
        } else {
            i3 = f3.hashCode();
        }
        int a2 = rd5.a(this.f, rd5.a(this.e, (i6 + i3) * 31, 31), 31);
        Matrix matrix = this.g;
        if (matrix != null) {
            i4 = matrix.hashCode();
        }
        return a2 + i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PaintViewScale(matrixArray=");
        zd8.a(this.f3816a, sb, ", curImgScale=");
        sb.append(this.b);
        sb.append(", curImgTx=");
        sb.append(this.c);
        sb.append(", curImgTy=");
        sb.append(this.d);
        sb.append(", isOnZooming=");
        sb.append(this.e);
        sb.append(", isOnZoomBack=");
        sb.append(this.f);
        sb.append(", matrix=");
        sb.append(this.g);
        sb.append(')');
        return sb.toString();
    }

    public ere(boolean z, boolean z2, Matrix matrix, int i) {
        float[] fArr = (i & 1) != 0 ? new float[9] : null;
        Float valueOf = (i & 2) != 0 ? Float.valueOf(1.0f) : null;
        Float valueOf2 = (i & 4) != 0 ? Float.valueOf(0.0f) : null;
        Float valueOf3 = (i & 8) != 0 ? Float.valueOf(0.0f) : null;
        z = (i & 16) != 0 ? false : z;
        z2 = (i & 32) != 0 ? false : z2;
        matrix = (i & 64) != 0 ? null : matrix;
        Intrinsics.checkNotNullParameter(fArr, "matrixArray");
        this.f3816a = fArr;
        this.b = valueOf;
        this.c = valueOf2;
        this.d = valueOf3;
        this.e = z;
        this.f = z2;
        this.g = matrix;
    }
}
