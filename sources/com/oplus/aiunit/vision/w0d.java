package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.ArrayList;

/* compiled from: MiscUtils.java */
/* loaded from: classes7.dex */
public final class w0d {

    /* renamed from: a  reason: collision with root package name */
    public static final PointF f11513a = new PointF();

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

    public static void d(web web, int i, ArrayList arrayList, web web2, afb afb) {
        if (web.a(i, afb.getName())) {
            String name = afb.getName();
            web2.getClass();
            web web3 = new web(web2);
            web3.f11664a.add(name);
            web web4 = new web(web3);
            web4.b = afb;
            arrayList.add(web4);
        }
    }
}
