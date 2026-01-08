package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.ArrayList;

/* compiled from: MiscUtils.java */
/* loaded from: classes.dex */
public final class x0d {

    /* renamed from: a  reason: collision with root package name */
    public static final PointF f11925a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static int c(float f, float f2) {
        boolean z;
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = i / i2;
        if ((i ^ i2) >= 0) {
            z = true;
        } else {
            z = false;
        }
        int i4 = i % i2;
        if (!z && i4 != 0) {
            i3--;
        }
        return i - (i2 * i3);
    }

    public static void d(xeb xeb, int i, ArrayList arrayList, xeb xeb2, bfb bfb) {
        if (xeb.a(i, bfb.getName())) {
            String name = bfb.getName();
            xeb2.getClass();
            xeb xeb3 = new xeb(xeb2);
            xeb3.f12076a.add(name);
            xeb xeb4 = new xeb(xeb3);
            xeb4.b = bfb;
            arrayList.add(xeb4);
        }
    }
}
