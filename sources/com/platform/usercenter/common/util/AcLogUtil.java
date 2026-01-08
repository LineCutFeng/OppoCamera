package com.platform.usercenter.common.util;

import android.util.Log;
import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.sd5;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.platform.usercenter.ac.env.AccountUrlProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: AcLogUtil.kt */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0007J\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0007J \u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\b\u0010\u0013\u001a\u00020\bH\u0007J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0007J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0007J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\b\u0010\u0018\u001a\u00020\bH\u0002J\u0018\u0010\u0019\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0007J\u0010\u0010\u001a\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\bH\u0007J\u0018\u0010\u001d\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/platform/usercenter/common/util/AcLogUtil;", "", "()V", "PERSIST_SYS_ASSERT_ENABLE", "", "PERSIST_SYS_ASSERT_PANIC", "PREFIX", "debugSwitch", "", "logImpl", "Lcom/platform/usercenter/common/util/IAcLogImpl;", "module", "d", "", TriggerEvent.NOTIFICATION_TAG, NotificationCompat.CATEGORY_MESSAGE, "e", "t", "", "getDebugSwitch", "getTag", "i", "i_ignore", "init", "isOpenSysLog", "s", "setLogImpl", "switchDebug", "switch", "w", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcLogUtil {
    private static final String PERSIST_SYS_ASSERT_ENABLE = "persist.sys.assert.enable";
    private static final String PERSIST_SYS_ASSERT_PANIC = "persist.sys.assert.panic";
    private static final String PREFIX = "AC_SDK";
    private static boolean debugSwitch;
    private static IAcLogImpl logImpl;
    public static final AcLogUtil INSTANCE = new AcLogUtil();
    private static String module = "AMS";

    private AcLogUtil() {
    }

    @JvmStatic
    public static final void d(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (getDebugSwitch()) {
            String tag = INSTANCE.getTag(str);
            IAcLogImpl iAcLogImpl = logImpl;
            if (iAcLogImpl != null) {
                iAcLogImpl.d(tag, str2);
            } else {
                Log.d(tag, str2);
            }
        }
    }

    @JvmStatic
    public static final void e(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (getDebugSwitch()) {
            String tag = INSTANCE.getTag(str);
            IAcLogImpl iAcLogImpl = logImpl;
            if (iAcLogImpl != null) {
                iAcLogImpl.e(tag, str2);
            } else {
                Log.e(tag, str2);
            }
        }
    }

    @JvmStatic
    public static final boolean getDebugSwitch() {
        if (AccountUrlProvider.isDebug() || debugSwitch || INSTANCE.isOpenSysLog()) {
            return true;
        }
        return false;
    }

    private final String getTag(String str) {
        return sd5.a(new StringBuilder("AC_SDK_"), module, '_', str);
    }

    @JvmStatic
    public static final void i(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (getDebugSwitch()) {
            String tag = INSTANCE.getTag(str);
            IAcLogImpl iAcLogImpl = logImpl;
            if (iAcLogImpl != null) {
                iAcLogImpl.i(tag, str2);
            } else {
                Log.i(tag, str2);
            }
        }
    }

    @JvmStatic
    public static final void i_ignore(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        String tag = INSTANCE.getTag(str);
        IAcLogImpl iAcLogImpl = logImpl;
        if (iAcLogImpl != null) {
            iAcLogImpl.i(tag, str2);
        } else {
            Log.i(tag, str2);
        }
    }

    @JvmStatic
    public static final void init(String str) {
        Intrinsics.checkNotNullParameter(str, "module");
        module = str;
    }

    private final boolean isOpenSysLog() {
        String str = AcSystemPropertyUtils.get(PERSIST_SYS_ASSERT_PANIC, GalleryOpenProvider.STRING_FALSE);
        String str2 = AcSystemPropertyUtils.get(PERSIST_SYS_ASSERT_ENABLE, GalleryOpenProvider.STRING_FALSE);
        if ((StringsKt__StringsJVMKt.equals(GalleryOpenProvider.STRING_TRUE, str, true)) || (StringsKt__StringsJVMKt.equals(GalleryOpenProvider.STRING_TRUE, str2, true))) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void s(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (AccountUrlProvider.isDebug()) {
            String tag = INSTANCE.getTag(str);
            IAcLogImpl iAcLogImpl = logImpl;
            if (iAcLogImpl != null) {
                iAcLogImpl.i(tag, str2);
            } else {
                Log.i(tag, str2);
            }
        }
    }

    @JvmStatic
    public static final void setLogImpl(IAcLogImpl iAcLogImpl) {
        Intrinsics.checkNotNullParameter(iAcLogImpl, "logImpl");
        logImpl = iAcLogImpl;
    }

    @JvmStatic
    public static final void switchDebug(boolean z) {
        debugSwitch = z;
    }

    @JvmStatic
    public static final void w(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (getDebugSwitch()) {
            String tag = INSTANCE.getTag(str);
            IAcLogImpl iAcLogImpl = logImpl;
            if (iAcLogImpl != null) {
                iAcLogImpl.w(tag, str2);
            } else {
                Log.w(tag, str2);
            }
        }
    }

    @JvmStatic
    public static final void e(String str, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.checkNotNullParameter(th, "t");
        if (getDebugSwitch()) {
            String tag = INSTANCE.getTag(str);
            IAcLogImpl iAcLogImpl = logImpl;
            StringBuilder a2 = d61.a(str2, '\n');
            a2.append(Log.getStackTraceString(th));
            String sb = a2.toString();
            if (iAcLogImpl != null) {
                iAcLogImpl.e(tag, sb);
            } else {
                Log.e(tag, sb);
            }
        }
    }
}
