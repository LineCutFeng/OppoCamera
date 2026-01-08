package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;

/* compiled from: PayLogUtil.java */
/* loaded from: classes11.dex */
public final class dve {
    public static void a(String str) {
        if (d()) {
            Log.d("PayLog:" + c(), str);
        }
    }

    public static void b(String str) {
        if (d()) {
            Log.e("PayLog:" + c(), str);
        }
    }

    public static String c() {
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int length = stackTrace.length;
        for (int i = 2; i < length; i++) {
            if (stackTrace[i].getClass() != dve.class) {
                String className = stackTrace[i].getClassName();
                return className.substring(className.lastIndexOf(".") + 1);
            }
        }
        return "";
    }

    public static boolean d() {
        boolean z;
        if (Log.isLoggable("PayLog", 2)) {
            return true;
        }
        String h = zzb.h("persist.sys.assert.panic");
        String h2 = zzb.h("persist.sys.assert.enable");
        if (h.equalsIgnoreCase(GalleryOpenProvider.STRING_TRUE) || h2.equalsIgnoreCase(GalleryOpenProvider.STRING_TRUE)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }
}
