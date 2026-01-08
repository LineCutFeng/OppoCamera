package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: LogWrapper.java */
/* loaded from: classes4.dex */
public final class d0c {

    /* renamed from: a  reason: collision with root package name */
    public static String f3073a = "TravelEngine";

    static {
        String a2 = vdo.a(new StringBuilder(), f3073a, "SDK");
        f3073a = a2;
        e(a2, "version: 1.1.7_96d889f9_202410081043 build time: 202410081043 build type: release commit: 96d889f9");
    }

    public static void a(String str, String str2) {
        if (f()) {
            String str3 = f3073a;
            StringBuilder a2 = yxh.a("[", str, "](");
            a2.append(Thread.currentThread().getName());
            a2.append(")");
            a2.append(str2);
            Log.d(str3, a2.toString());
        }
    }

    public static void b(String str, String str2) {
        String str3 = f3073a;
        StringBuilder a2 = yxh.a("[", str, "](");
        a2.append(Thread.currentThread().getName());
        a2.append(")");
        a2.append(str2);
        Log.e(str3, a2.toString());
    }

    public static void c(String str, String str2, Exception exc) {
        String str3 = f3073a;
        StringBuilder a2 = yxh.a("[", str, "](");
        a2.append(Thread.currentThread().getName());
        a2.append(")");
        a2.append(str2);
        Log.e(str3, a2.toString(), exc);
    }

    public static void d(String str, String str2, Throwable th) {
        String str3 = f3073a;
        StringBuilder a2 = yxh.a("[", str, "](");
        a2.append(Thread.currentThread().getName());
        a2.append(")");
        a2.append(str2);
        Log.e(str3, a2.toString(), th);
    }

    public static void e(String str, String str2) {
        String str3 = f3073a;
        StringBuilder a2 = yxh.a("[", str, "](");
        a2.append(Thread.currentThread().getName());
        a2.append(")");
        a2.append(str2);
        Log.i(str3, a2.toString());
    }

    public static boolean f() {
        try {
            return StringsKt__StringsKt.contains$default(fpl.a(), GalleryOpenProvider.STRING_TRUE, false, 2, (Object) null);
        } catch (Throwable th) {
            Log.e(f3073a, "isEnable: ", th);
            return true;
        }
    }

    public static void g(String str, String str2) {
        String str3 = f3073a;
        StringBuilder a2 = yxh.a("[", str, "](");
        a2.append(Thread.currentThread().getName());
        a2.append(")");
        a2.append(str2);
        Log.w(str3, a2.toString());
    }
}
