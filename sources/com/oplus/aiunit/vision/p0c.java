package com.oplus.aiunit.vision;

import android.util.Log;
import java.util.HashSet;

/* compiled from: Logger.java */
/* loaded from: classes.dex */
public final class p0c {

    /* renamed from: a  reason: collision with root package name */
    public static final g0c f8300a = new g0c();

    public static void a() {
        f8300a.getClass();
    }

    public static void b(String str) {
        f8300a.getClass();
        HashSet hashSet = g0c.f4358a;
        if (!hashSet.contains(str)) {
            Log.w("LOTTIE", str, null);
            hashSet.add(str);
        }
    }

    public static void c(String str, Throwable th) {
        f8300a.getClass();
        HashSet hashSet = g0c.f4358a;
        if (!hashSet.contains(str)) {
            Log.w("LOTTIE", str, th);
            hashSet.add(str);
        }
    }
}
