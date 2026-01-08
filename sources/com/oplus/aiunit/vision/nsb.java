package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LnsSlotPoseRetriever.kt */
/* loaded from: classes9.dex */
public final class nsb {

    /* renamed from: a  reason: collision with root package name */
    public final float f7748a;
    public final float b;
    public final float c;
    public final float d;
    public float e;
    public float f;
    public final float g;
    public final int h;

    public nsb(msb msb) {
        Intrinsics.checkNotNullParameter(msb, "lnsSlotPoseRecorder");
        this.f7748a = msb.f7315a;
        this.b = msb.b;
        this.c = msb.c;
        this.d = msb.d;
        float f = msb.e;
        this.e = f;
        this.f = f;
        this.g = msb.f;
        this.h = msb.g;
    }

    public final Matrix a() {
        Matrix matrix = new Matrix();
        float f = this.e;
        float f2 = this.f;
        float f3 = this.c;
        float f4 = this.d;
        matrix.postScale(f, f2, f3, f4);
        matrix.postRotate(this.g, f3, f4);
        matrix.postTranslate(this.f7748a, this.b);
        return matrix;
    }
}
