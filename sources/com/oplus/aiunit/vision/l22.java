package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Size;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BestTakeExt.kt */
/* loaded from: classes8.dex */
public final class l22 {

    /* renamed from: a  reason: collision with root package name */
    public static final eu0 f6590a = new eu0(1);

    @JvmStatic
    public static final ub a(y15 y15, vm7 vm7, float[] fArr) {
        boolean z;
        Intrinsics.checkNotNullParameter(y15, "faceInfo");
        Intrinsics.checkNotNullParameter(vm7, "attr");
        Size a2 = z15.a(y15);
        byte[] bArr = y15.r;
        Rect rect = y15.b;
        PointF[] pointFArr = y15.u;
        if (!(pointFArr instanceof PointF[])) {
            pointFArr = null;
        }
        float f = y15.x;
        if (f > 0.35f) {
            z = true;
        } else {
            z = false;
        }
        float f2 = y15.m;
        float f3 = y15.l;
        float f4 = y15.n;
        float f5 = y15.y;
        float f6 = y15.z;
        byte[] bArr2 = y15.v;
        int i = y15.w;
        int i2 = y15.g;
        int i3 = y15.h;
        String valueOf = String.valueOf(y15.f12357a);
        int i4 = y15.B;
        int i5 = y15.e;
        float f7 = vm7.F;
        float f8 = vm7.G;
        float f9 = vm7.L;
        float f10 = vm7.J;
        float f11 = vm7.H;
        float f12 = vm7.M;
        float f13 = vm7.K;
        return new ub(bArr, fArr, Integer.valueOf(i5), rect, pointFArr, z, f, f2, f3, f4, f5, f6, bArr2, i, i2, i3, valueOf, f7, f11, f10, f9, f12, vm7.I, f13, f8, i4, "", a2.getWidth(), a2.getHeight(), BmLocated.HALF_RIGHT_BOTTOM, 0);
    }

    public static final boolean b(int i, int i2) {
        if ((i & i2) == 0 && (i & (i2 << 16)) == 0) {
            return false;
        }
        return true;
    }

    public static final boolean c(int i) {
        return !b(i, 8);
    }

    public static boolean d(String str) {
        boolean z;
        boolean c = fy6.c();
        if (!t1l.v0.toString().equals(str) || c) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb = new StringBuilder("isFromExtLockCameraAndUnlockNow  mMediaSetPath = ");
        sb.append(str);
        sb.append(", isKeyguardLocked = ");
        sb.append(c);
        sb.append(", result = ");
        mz4.c(sb, z, "CameraUtil");
        return z;
    }

    public static final boolean e(int i) {
        return !b(i, 2);
    }

    public static int f(int i, boolean z) {
        if (z) {
            return i & -65;
        }
        return i | 64;
    }

    public static final int g(int i, boolean z, boolean z2) {
        int i2 = 524288;
        if (z) {
            if (!z2) {
                i2 = 8;
            }
            return i & (~i2);
        }
        if (!z2) {
            i2 = 8;
        }
        return i | i2;
    }

    public static final int h(int i, boolean z, boolean z2) {
        int i2 = 131072;
        if (z) {
            if (!z2) {
                i2 = 2;
            }
            return i & (~i2);
        }
        if (!z2) {
            i2 = 2;
        }
        return i | i2;
    }

    @JvmStatic
    public static final void i(List list) {
        Intrinsics.checkNotNullParameter(list, "tasks");
        if (list.size() > 1) {
            Collections.sort(list, f6590a);
        }
    }
}
