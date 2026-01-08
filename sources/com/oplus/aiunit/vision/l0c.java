package com.oplus.aiunit.vision;

import android.util.Log;
import java.util.HashSet;

/* compiled from: Logger.java */
/* loaded from: classes7.dex */
public final class l0c {

    /* renamed from: a  reason: collision with root package name */
    public static final f0c f6569a = new f0c();

    public static void a() {
        f6569a.getClass();
    }

    public static void b(String str) {
        f6569a.getClass();
        HashSet hashSet = f0c.f3910a;
        if (!hashSet.contains(str)) {
            Log.w("LOG_Effective", str, null);
            hashSet.add(str);
        }
    }

    public static void c(String str, Throwable th) {
        f6569a.getClass();
        HashSet hashSet = f0c.f3910a;
        if (!hashSet.contains(str)) {
            Log.w("LOG_Effective", str, th);
            hashSet.add(str);
        }
    }
}
