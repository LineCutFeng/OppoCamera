package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.q38;
import java.util.LinkedList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* compiled from: ContentPoseExt.kt */
@SourceDebugExtension({"SMAP\nContentPoseExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentPoseExt.kt\ncom/oplus/gallery/cobox/systems/transform/ContentPoseExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n1#2:144\n*E\n"})
/* loaded from: classes8.dex */
public final class it4 {

    /* compiled from: ContentPoseExt.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $roundedLeftHeight;
        final /* synthetic */ int $roundedRightHeight;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2) {
            super(0);
            this.$roundedLeftHeight = i;
            this.$roundedRightHeight = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cfi.a("[ContentPose.height] the content pose isn't orthogonal any more, the height of left border is ", this.$roundedLeftHeight, ", but the height of right border is ", this.$roundedRightHeight);
        }
    }

    public static final void a(ht4 ht4, g38 g38) {
        Intrinsics.checkNotNullParameter(ht4, "<this>");
        Intrinsics.checkNotNullParameter(g38, "matrix");
        ht4.f5217a.a(g38);
        ht4.b.a(g38);
        ht4.c.a(g38);
        ht4.d.a(g38);
    }

    public static final float b(ht4 ht4) {
        Intrinsics.checkNotNullParameter(ht4, "<this>");
        Intrinsics.checkNotNullParameter(ht4, "<this>");
        float[] fArr = ht4.b.f8797a;
        float f = fArr[1];
        float[] fArr2 = ht4.f5217a.f8797a;
        return (float) ((((double) ((float) Math.atan2((double) (f - fArr2[1]), (double) (fArr[0] - fArr2[0])))) * 180.0d) / 3.141592653589793d);
    }

    public static final float c(ht4 ht4) {
        float f;
        Intrinsics.checkNotNullParameter(ht4, "<this>");
        float[] fArr = ht4.c.f8797a;
        float f2 = fArr[0];
        float[] fArr2 = ht4.f5217a.f8797a;
        Float valueOf = Float.valueOf((float) Math.hypot((double) (f2 - fArr2[0]), (double) (fArr[1] - fArr2[1])));
        if (Float.isNaN(valueOf.floatValue())) {
            valueOf = null;
        }
        float f3 = 0.0f;
        if (valueOf != null) {
            f = valueOf.floatValue();
        } else {
            f = 0.0f;
        }
        float[] fArr3 = ht4.d.f8797a;
        float f4 = fArr3[0];
        float[] fArr4 = ht4.b.f8797a;
        Float valueOf2 = Float.valueOf((float) Math.hypot((double) (f4 - fArr4[0]), (double) (fArr3[1] - fArr4[1])));
        if (Float.isNaN(valueOf2.floatValue())) {
            valueOf2 = null;
        }
        if (valueOf2 != null) {
            f3 = valueOf2.floatValue();
        }
        int roundToInt = MathKt.roundToInt(f);
        int roundToInt2 = MathKt.roundToInt(f3);
        if (roundToInt != roundToInt2) {
            cj.d("ContentPoseExt", null, new a(roundToInt, roundToInt2), 2);
        }
        return f;
    }

    public static final q38 d(ht4 ht4) {
        Intrinsics.checkNotNullParameter(ht4, "<this>");
        LinkedList linkedList = q38.c;
        q38 a2 = q38.a.a();
        a2.n0(ht4.f5217a.f8797a[0]);
        q38 q38 = ht4.f5217a;
        a2.t0(q38.f8797a[1]);
        a2.G0(q38.f8797a[2]);
        a2.X(1.0f);
        return a2;
    }

    public static final q38 e(ht4 ht4) {
        float f;
        Intrinsics.checkNotNullParameter(ht4, "<this>");
        LinkedList linkedList = q38.c;
        q38 a2 = q38.a.a();
        Intrinsics.checkNotNullParameter(ht4, "<this>");
        float[] fArr = ht4.b.f8797a;
        float f2 = fArr[0];
        float[] fArr2 = ht4.f5217a.f8797a;
        Float valueOf = Float.valueOf((float) Math.hypot((double) (f2 - fArr2[0]), (double) (fArr[1] - fArr2[1])));
        if (Float.isNaN(valueOf.floatValue())) {
            valueOf = null;
        }
        float f3 = 0.0f;
        if (valueOf != null) {
            f = valueOf.floatValue();
        } else {
            f = 0.0f;
        }
        float[] fArr3 = ht4.d.f8797a;
        float f4 = fArr3[0];
        float[] fArr4 = ht4.c.f8797a;
        Float valueOf2 = Float.valueOf((float) Math.hypot((double) (f4 - fArr4[0]), (double) (fArr3[1] - fArr4[1])));
        if (Float.isNaN(valueOf2.floatValue())) {
            valueOf2 = null;
        }
        if (valueOf2 != null) {
            f3 = valueOf2.floatValue();
        }
        int roundToInt = MathKt.roundToInt(f);
        int roundToInt2 = MathKt.roundToInt(f3);
        if (roundToInt != roundToInt2) {
            cj.d("ContentPoseExt", null, new jt4(roundToInt, roundToInt2), 2);
        }
        a2.n0(f);
        a2.t0(c(ht4));
        a2.G0(1.0f);
        a2.X(1.0f);
        return a2;
    }

    public static final ht4 f(g38 g38) {
        ht4 ht4;
        Intrinsics.checkNotNullParameter(g38, "<this>");
        LinkedList linkedList = ht4.e;
        synchronized (linkedList) {
            ht4 = (ht4) linkedList.poll();
            if (ht4 != null) {
                Intrinsics.checkNotNull(ht4);
                ht4.a();
            } else {
                ht4 = new ht4(0);
            }
        }
        ht4.a();
        a(ht4, g38);
        return ht4;
    }
}
