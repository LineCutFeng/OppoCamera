package com.oplus.aiunit.aikit.base.utils;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.eq;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.ExceptionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LogUtil {
    private static boolean isDebug;
    public static final LogUtil INSTANCE = new LogUtil();
    private static String preTag = "LogUtil--";

    private LogUtil() {
    }

    @JvmStatic
    public static final void d(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (isDebug) {
            String str3 = preTag;
            Log.d(str3 + str, str2);
        }
    }

    @JvmStatic
    public static final void e(String str, Exception exc) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        if (exc != null) {
            Log.e(eq.a(preTag, str), ExceptionsKt.stackTraceToString(exc));
        }
    }

    @JvmStatic
    public static final void i(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        String str3 = preTag;
        Log.i(str3 + str, str2);
    }

    @JvmStatic
    public static final void v(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (isDebug) {
            String str3 = preTag;
            Log.v(str3 + str, str2);
        }
    }

    @JvmStatic
    public static final void w(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        String str3 = preTag;
        Log.w(str3 + str, str2);
    }

    public final String getPreTag() {
        return preTag;
    }

    public final boolean isDebug() {
        return isDebug;
    }

    public final void setDebug(boolean z) {
        isDebug = z;
    }

    public final void setPreTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        preTag = str;
    }

    @JvmStatic
    public static final void d(String str, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, NotificationCompat.CATEGORY_MESSAGE);
        if (isDebug) {
            Log.d(eq.a(preTag, str), function0.invoke());
        }
    }

    @JvmStatic
    public static final void e(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        String str3 = preTag;
        Log.e(str3 + str, str2);
    }

    @JvmStatic
    public static final void e(String str, String str2, Exception exc) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "s");
        Intrinsics.checkNotNullParameter(exc, "e");
        String str3 = preTag;
        Log.v(str3 + str, str2, exc);
    }

    @JvmStatic
    public static final void e(String str, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "s");
        Intrinsics.checkNotNullParameter(th, "t");
        String str3 = preTag;
        Log.v(str3 + str, str2, th);
    }

    @JvmStatic
    public static final void e(String str, Throwable th) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        if (th != null) {
            Log.e(eq.a(preTag, str), ExceptionsKt.stackTraceToString(th));
        }
    }
}
