package com.oplus.aiunit.vision;

import androidx.annotation.Size;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ArraysExt.kt */
/* loaded from: classes9.dex */
public final class t61 {

    /* compiled from: ArraysExt.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<ByteArray.toFloatArray> conversion failed:";
        }
    }

    @Size(9)
    public static final float[] a(float[] fArr, @Size(9) float[] fArr2) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        Intrinsics.checkNotNullParameter(fArr2, "rhs");
        float f = fArr[3];
        float f2 = fArr2[1];
        float f3 = f * f2;
        float f4 = fArr[6];
        float f5 = fArr2[2];
        float f6 = f4 * f5;
        float f7 = fArr[1];
        float f8 = fArr2[0];
        float f9 = fArr[4];
        float f10 = f2 * f9;
        float f11 = fArr[7];
        float f12 = f11 * f5;
        float f13 = fArr[5];
        float f14 = fArr2[1] * f13;
        float f15 = fArr[8];
        float f16 = f5 * f15;
        float f17 = fArr[0];
        float f18 = fArr2[4];
        float f19 = (f * f18) + (fArr2[3] * f17);
        float f20 = fArr2[5];
        float f21 = fArr[1];
        float f22 = fArr2[3];
        float f23 = f9 * f18;
        float f24 = fArr[2];
        float f25 = f13 * fArr2[4];
        float f26 = f17 * fArr2[6];
        float f27 = fArr[3];
        float f28 = fArr2[7];
        float f29 = (f27 * f28) + f26;
        float f30 = fArr2[8];
        float f31 = fArr2[6];
        return new float[]{f6 + f3 + (fArr[0] * fArr2[0]), f12 + f10 + (f7 * f8), f16 + f14 + (fArr[2] * f8), (f4 * f20) + f19, (f11 * f20) + f23 + (f21 * f22), (f20 * f15) + f25 + (f22 * f24), (f4 * f30) + f29, (f11 * f30) + (fArr[4] * f28) + (f21 * f31), (f15 * f30) + (fArr[5] * fArr2[7]) + (f24 * f31)};
    }

    public static final float[] b(int i, int i2, int i3, float[] fArr) {
        float[] fArr2;
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        int i4 = i3 % 90;
        if (i4 != 0) {
            kg8.s("ArraysExt", 3, null, new r61(i4), 4);
            return fArr;
        } else if (i <= 0 || i2 <= 0) {
            kg8.s("ArraysExt", 3, null, new s61(i, i2), 4);
            return fArr;
        } else {
            if (i3 < 0) {
                i3 = (i3 % 360) + 360;
            }
            int i5 = i3 % 360;
            if (i5 == 90) {
                fArr2 = new float[i * i2];
                for (int i6 = 0; i6 < i2; i6++) {
                    for (int i7 = 0; i7 < i; i7++) {
                        fArr2[((i2 - 1) - i6) + (i7 * i2)] = fArr[(i6 * i) + i7];
                    }
                }
            } else if (i5 == 180) {
                fArr2 = new float[i * i2];
                for (int i8 = 0; i8 < i2; i8++) {
                    for (int i9 = 0; i9 < i; i9++) {
                        fArr2[((i - 1) - i9) + (((i2 - 1) - i8) * i)] = fArr[(i8 * i) + i9];
                    }
                }
            } else if (i5 != 270) {
                return fArr;
            } else {
                fArr2 = new float[i * i2];
                for (int i10 = 0; i10 < i2; i10++) {
                    for (int i11 = 0; i11 < i; i11++) {
                        fArr2[(((i - 1) - i11) * i2) + i10] = fArr[(i10 * i) + i11];
                    }
                }
            }
            return fArr2;
        }
    }

    public static FloatBuffer c(float[] fArr) {
        ByteOrder nativeOrder = ByteOrder.nativeOrder();
        Intrinsics.checkNotNullExpressionValue(nativeOrder, "nativeOrder(...)");
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        Intrinsics.checkNotNullParameter(nativeOrder, "order");
        FloatBuffer put = ByteBuffer.allocateDirect(fArr.length * 4).order(nativeOrder).asFloatBuffer().put(fArr);
        put.position(0);
        Intrinsics.checkNotNullExpressionValue(put, "apply(...)");
        return put;
    }

    public static final float[] d(byte[] bArr) {
        Object obj;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        try {
            Result.Companion companion = Result.Companion;
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            wrap.order(ByteOrder.nativeOrder());
            FloatBuffer asFloatBuffer = wrap.asFloatBuffer();
            float[] fArr = new float[asFloatBuffer.remaining()];
            asFloatBuffer.get(fArr);
            obj = Result.m99constructorimpl(fArr);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.m("ArraysExt", 3, r0, a.INSTANCE);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (float[]) obj;
    }
}
