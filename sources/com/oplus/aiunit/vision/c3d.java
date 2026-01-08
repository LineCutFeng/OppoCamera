package com.oplus.aiunit.vision;

import android.opengl.Matrix;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ModelMatrixConvertor.kt */
@SourceDebugExtension({"SMAP\nModelMatrixConvertor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModelMatrixConvertor.kt\ncom/oplus/gallery/videoeditorpage/utlis/ModelMatrixConvertor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n1#2:89\n*E\n"})
/* loaded from: classes11.dex */
public final class c3d {

    /* renamed from: a  reason: collision with root package name */
    public final float[] f2632a;
    public final float[] b;
    public final Lazy c = LazyKt.lazy(a.INSTANCE);

    /* compiled from: ModelMatrixConvertor.kt */
    @SourceDebugExtension({"SMAP\nModelMatrixConvertor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModelMatrixConvertor.kt\ncom/oplus/gallery/videoeditorpage/utlis/ModelMatrixConvertor$resultMatrix$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n1#2:89\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<float[]> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final float[] invoke() {
            float[] fArr = new float[16];
            Matrix.setIdentityM(fArr, 0);
            return fArr;
        }
    }

    public c3d(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "coordinateTransformMatrix");
        this.f2632a = fArr;
        float[] fArr2 = new float[16];
        boolean z = false;
        Matrix.invertM(fArr2, 0, fArr, 0);
        this.b = fArr2;
        if (!(fArr.length >= 16 ? true : z)) {
            throw new IllegalArgumentException("Matrix array must have at least 16 elements.".toString());
        }
    }

    public final float[] a(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "modelMatrix");
        float[] fArr2 = (float[]) this.c.getValue();
        Intrinsics.checkNotNullParameter(fArr, "modelMatrix");
        Intrinsics.checkNotNullParameter(fArr2, "result");
        Matrix.multiplyMM(fArr2, 0, this.f2632a, 0, fArr, 0);
        Matrix.multiplyMM(fArr2, 0, fArr2, 0, this.b, 0);
        return fArr2;
    }
}
