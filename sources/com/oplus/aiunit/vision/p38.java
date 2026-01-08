package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FloatVec3.kt */
/* loaded from: classes8.dex */
public final class p38 extends q38 {
    public static final /* synthetic */ int d = 0;

    /* compiled from: FloatVec3.kt */
    @SourceDebugExtension({"SMAP\nFloatVec3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatVec3.kt\ncom/oplus/gallery/cobox/math3d/arithmetic/FloatVec3$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a {
        public static p38 a(float f, float f2, float f3) {
            return new p38(new float[]{f, f2, f3, 0.0f}, 0);
        }

        public static p38 b(float[] fArr) {
            int i = p38.d;
            Intrinsics.checkNotNullParameter(fArr, "data");
            p38 p38 = new p38();
            Intrinsics.checkNotNullParameter(fArr, MapBundleKey.MapObjKey.OBJ_SRC);
            p38.c();
            ArraysKt.copyInto(fArr, p38.f8797a, 0, 0, Math.min(4, fArr.length - 0));
            return p38;
        }
    }

    static {
        new a();
    }

    public p38() {
        super(new float[4]);
    }

    @Override // com.oplus.aiunit.vision.q38
    public final q38 k() {
        float[] fArr = this.f8797a;
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        return new p38(copyOf);
    }

    @Override // com.oplus.aiunit.vision.q38
    public final q38 n(float f, float f2, float f3, float f4) {
        super.n(f, f2, f3, f4);
        return this;
    }

    @Override // com.oplus.aiunit.vision.q38, java.lang.Object
    public final String toString() {
        float[] fArr = this.f8797a;
        float f = fArr[0];
        float f2 = fArr[1];
        return j61.a(d0f.a("FloatVec3(x=", f, ", y=", f2, ", z="), fArr[2], ")");
    }

    public p38(float[] fArr, int i) {
        super(fArr);
    }
}
