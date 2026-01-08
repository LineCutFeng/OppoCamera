package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LogUtils.kt */
/* loaded from: classes5.dex */
public final class c0c {
    @JvmStatic
    public static final void a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        d(3, str, str2);
    }

    @JvmStatic
    public static final void b(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        d(6, str, str2);
    }

    @JvmStatic
    public static final void c(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        d(4, str, str2);
    }

    @JvmStatic
    public static final void d(int i, String str, String str2) {
        if (i >= 2) {
            String b = lda.b("SuperText.", str);
            if (i == 2) {
                Log.v(b, str2);
            } else if (i == 3) {
                Log.d(b, str2);
            } else if (i == 4) {
                Log.i(b, str2);
            } else if (i == 5) {
                Log.w(b, str2);
            } else if (i == 6) {
                Log.e(b, str2);
            }
        }
    }

    @JvmStatic
    public static final void e(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        d(5, str, str2);
    }
}
