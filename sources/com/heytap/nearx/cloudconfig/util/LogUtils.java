package com.heytap.nearx.cloudconfig.util;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.j0c;
import com.oplus.aiunit.vision.sd5;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LogUtils.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J=\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000b\"\u00020\u0001¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000b\"\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u000eJ=\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000b\"\u00020\u0001¢\u0006\u0004\b\u0010\u0010\u000eJ=\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000b\"\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u000eJ=\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000b\"\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u000eR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/heytap/nearx/cloudconfig/util/LogUtils;", "", "Lcom/oplus/aiunit/vision/j0c;", "logger", "", "attach", "", TriggerEvent.NOTIFICATION_TAG, "format", "", "throwable", "", MapBundleKey.MapObjKey.OBJ_SL_OBJ, "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;[Ljava/lang/Object;)V", "e", "i", "v", "w", "Lcom/oplus/aiunit/vision/j0c;", "<init>", "()V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class LogUtils {
    public static final LogUtils INSTANCE = new LogUtils();
    private static j0c logger;

    private LogUtils() {
    }

    public static /* synthetic */ void d$default(LogUtils logUtils, String str, String str2, Throwable th, Object[] objArr, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        logUtils.d(str, str2, th, objArr);
    }

    public static /* synthetic */ void e$default(LogUtils logUtils, String str, String str2, Throwable th, Object[] objArr, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        logUtils.e(str, str2, th, objArr);
    }

    public static /* synthetic */ void i$default(LogUtils logUtils, String str, String str2, Throwable th, Object[] objArr, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        logUtils.i(str, str2, th, objArr);
    }

    public static /* synthetic */ void v$default(LogUtils logUtils, String str, String str2, Throwable th, Object[] objArr, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        logUtils.v(str, str2, th, objArr);
    }

    public static /* synthetic */ void w$default(LogUtils logUtils, String str, String str2, Throwable th, Object[] objArr, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        logUtils.w(str, str2, th, objArr);
    }

    public final void attach(j0c j0c) {
        Intrinsics.checkParameterIsNotNull(j0c, "logger");
        logger = j0c;
    }

    public final void d(String str, String str2, Throwable th, Object... objArr) {
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        j0c j0c = logger;
        if (j0c != null) {
            j0c.a(str, str2, th, objArr);
        }
    }

    public final void e(String str, String str2, Throwable th, Object... objArr) {
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        j0c j0c = logger;
        if (j0c != null) {
            j0c.c(str, str2, th, objArr);
        }
    }

    public final void i(String str, String str2, Throwable th, Object... objArr) {
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        j0c j0c = logger;
        if (j0c != null) {
            j0c.f(str, str2, th, objArr);
        }
    }

    public final void v(String str, String str2, Throwable th, Object... objArr) {
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        j0c j0c = logger;
        if (j0c != null) {
            j0c.i(str, str2, th, objArr);
        }
    }

    public final void w(String str, String str2, Throwable th, Object... objArr) {
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        j0c j0c = logger;
        if (j0c != null) {
            j0c.k(str, str2, th, objArr);
        }
    }
}
