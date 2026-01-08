package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Log.kt */
/* loaded from: classes10.dex */
public final class lzb {

    /* renamed from: a  reason: collision with root package name */
    public static final int f6985a;

    static {
        if (!((Boolean) j7i.f.getValue()).booleanValue()) {
            f6985a = 5;
        }
    }

    public static void a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        if (f6985a <= 3) {
            Log.d("question::".concat(str), c(str2));
        }
    }

    public static void b(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        if (f6985a <= 6) {
            Log.e(lda.b("question::", str), c(str2));
        }
    }

    public static String c(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "null or empty";
        }
        return str;
    }

    public static void d(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        if (f6985a <= 4) {
            Log.i("question::".concat(str), c(str2));
        }
    }

    public static void e(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        if (f6985a <= 5) {
            Log.w("question::".concat(str), c(str2));
        }
    }
}
