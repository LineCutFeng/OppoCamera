package com.customer.feedback.sdk.util;

import android.content.Context;
import android.util.Log;
import com.customer.feedback.sdk.feedbacka;
import com.oplus.aiunit.vision.o58;
import com.oplus.aiunit.vision.seo;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\f\u001a\u00020\u0007H\u0003J\u001a\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0007J\u001a\u0010\u0011\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0007J$\u0010\u0011\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J\u001a\u0010\u0011\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0013H\u0007J\u001a\u0010\u0014\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0007J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u001a\u0010\u0016\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0007J\u001a\u0010\u0017\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/customer/feedback/sdk/util/LogUtil;", "", "()V", "SEPRATEOR", "", "TAG", "isDebugMode", "", "()Z", "setDebugMode", "(Z)V", "special", "checkDebug", "d", "", TriggerEvent.NOTIFICATION_TAG, "debugInfo", "e", "Ljava/lang/Exception;", "", "i", "setIsDebugMode", "v", "w", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LogUtil {
    private static final String SEPRATEOR = "->";
    public static final String TAG = "feedbackSDK";
    public static final LogUtil INSTANCE = new LogUtil();
    private static final String special = "feedbackSDK16.1.5";
    private static boolean isDebugMode = checkDebug();

    static {
        Context context = feedbacka.f1359feedbackf;
    }

    private LogUtil() {
    }

    @JvmStatic
    private static final boolean checkDebug() {
        String c = seo.c("persist.sys.assert.panic", GalleryOpenProvider.STRING_FALSE);
        String c2 = seo.c("persist.sys.assert.enable", GalleryOpenProvider.STRING_FALSE);
        if ((StringsKt__StringsJVMKt.equals(c, GalleryOpenProvider.STRING_TRUE, true)) || (StringsKt__StringsJVMKt.equals(c2, GalleryOpenProvider.STRING_TRUE, true))) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void d(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "debugInfo");
        if (isDebugMode) {
            Log.d(str, special + SEPRATEOR + str2);
        }
    }

    @JvmStatic
    public static final void e(String str, Throwable th) {
        Intrinsics.checkNotNullParameter(th, "e");
        if (isDebugMode) {
            Log.e(str, special + SEPRATEOR + th);
        }
    }

    @JvmStatic
    public static final void i(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "debugInfo");
        if (isDebugMode) {
            Log.i(str, special + SEPRATEOR + str2);
        }
    }

    @JvmStatic
    public static final void setIsDebugMode(boolean z) {
        isDebugMode = z;
    }

    @JvmStatic
    public static final void v(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "debugInfo");
        if (isDebugMode) {
            Log.v(str, special + SEPRATEOR + str2);
        }
    }

    @JvmStatic
    public static final void w(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "debugInfo");
        if (isDebugMode) {
            Log.w(str, special + SEPRATEOR + str2);
        }
    }

    public final boolean isDebugMode() {
        return isDebugMode;
    }

    public final void setDebugMode(boolean z) {
        isDebugMode = z;
    }

    @JvmStatic
    public static final void e(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "debugInfo");
        if (isDebugMode) {
            Log.e(str, special + SEPRATEOR + str2);
        }
    }

    @JvmStatic
    public static final void e(String str, String str2, Exception exc) {
        Intrinsics.checkNotNullParameter(str2, "debugInfo");
        if (isDebugMode) {
            Log.e(str, o58.a(new StringBuilder(), special, SEPRATEOR, str2), exc);
        }
    }
}
