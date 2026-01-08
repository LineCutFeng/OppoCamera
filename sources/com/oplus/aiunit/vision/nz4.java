package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Crypto.java */
/* loaded from: classes.dex */
public final class nz4 {
    public static final Object b = new Object();
    public static final AtomicBoolean c = new AtomicBoolean(false);
    @SuppressLint({"StaticFieldLeak"})
    public static volatile nz4 d;

    /* renamed from: a  reason: collision with root package name */
    public a05 f7842a;

    public static mzj a(String str) {
        return b().f7842a.a(str, null);
    }

    public static nz4 b() {
        if (d == null) {
            synchronized (b) {
                if (d == null) {
                    d = new nz4();
                }
            }
        }
        return d;
    }

    public static void c(@NonNull c05 c05) {
        AtomicBoolean atomicBoolean = c;
        if (!atomicBoolean.get()) {
            nz4 b2 = b();
            synchronized (b2) {
                if (b2.f7842a == null) {
                    b2.f7842a = new a05(c05);
                }
            }
            atomicBoolean.set(true);
        }
    }

    public static void d(mzj mzj) {
        boolean z;
        a05 a05 = b().f7842a;
        a05.getClass();
        if (mzj.h) {
            z = false;
        } else {
            mzj.f.removeCallbacks(mzj.g);
            mzj.a();
            z = true;
        }
        if (z) {
            a05.f1738a.release(mzj);
        }
    }
}
