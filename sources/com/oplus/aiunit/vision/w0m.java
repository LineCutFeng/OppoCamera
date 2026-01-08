package com.oplus.aiunit.vision;

import android.os.Looper;
import kotlin.jvm.JvmStatic;

/* compiled from: ThreadUtils.kt */
/* loaded from: classes11.dex */
public final class w0m {
    public static String a() {
        boolean z;
        Class<?> cls = dpl.f3374a;
        String b = dpl.b(sr4.j);
        if (b.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return dpl.b(sr4.i);
        }
        return b;
    }

    public static String b() {
        boolean z;
        boolean z2;
        Class<?> cls = dpl.f3374a;
        String b = dpl.b(sr4.h);
        boolean z3 = true;
        if (b.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return b;
        }
        String b2 = dpl.b(sr4.g);
        if (b2.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return b2;
        }
        String b3 = dpl.b(sr4.f);
        if (b3.length() <= 0) {
            z3 = false;
        }
        if (z3) {
            return b3;
        }
        return dpl.b(sr4.k);
    }

    @JvmStatic
    public static final boolean c() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return true;
        }
        return false;
    }
}
