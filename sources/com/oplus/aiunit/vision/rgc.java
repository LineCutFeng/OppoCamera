package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.baidu.mapauto.auth.net.a;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Math2DUtil.kt */
/* loaded from: classes9.dex */
public final class rgc {

    /* renamed from: a  reason: collision with root package name */
    public static final zxi f9469a = new zxi();

    @JvmStatic
    public static final float a(float f, float f2, float f3, float f4) {
        return (float) Math.hypot((double) (f3 - f), (double) (f4 - f2));
    }

    @JvmStatic
    public static final boolean b(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        boolean z;
        Intrinsics.checkNotNullParameter(pointF, a.b);
        Intrinsics.checkNotNullParameter(pointF2, "b");
        Intrinsics.checkNotNullParameter(pointF3, "c");
        Intrinsics.checkNotNullParameter(pointF4, "d");
        Intrinsics.checkNotNullParameter(pointF, "leftTopOne");
        Intrinsics.checkNotNullParameter(pointF2, "rightBottomOne");
        Intrinsics.checkNotNullParameter(pointF3, "leftTopTwo");
        Intrinsics.checkNotNullParameter(pointF4, "rightBottomTwo");
        if (Math.min(pointF.x, pointF2.x) > Math.max(pointF3.x, pointF4.x) || Math.min(pointF3.x, pointF4.x) > Math.max(pointF.x, pointF2.x) || Math.min(pointF.y, pointF2.y) > Math.max(pointF3.y, pointF4.y) || Math.min(pointF3.y, pointF4.y) > Math.max(pointF.y, pointF2.y)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        float c = c(pointF, pointF3, pointF4);
        float c2 = c(pointF2, pointF3, pointF4);
        float c3 = c(pointF3, pointF, pointF2);
        float c4 = c(pointF4, pointF, pointF2);
        if (c * c2 >= 0.0f || c3 * c4 >= 0.0f) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final float c(PointF pointF, PointF pointF2, PointF pointF3) {
        float f = pointF3.y;
        float f2 = pointF.y;
        float f3 = pointF2.x;
        float f4 = pointF.x;
        float f5 = f3 - f4;
        float f6 = pointF2.y - f2;
        return f8d.a(pointF3.x, f4, f6, f5 * (f - f2));
    }
}
