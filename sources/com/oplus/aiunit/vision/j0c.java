package com.oplus.aiunit.vision;

import android.util.Log;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.heytap.common.LogLevel;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FilenameUtils;

/* compiled from: Logger.kt */
/* loaded from: classes6.dex */
public final class j0c {

    /* renamed from: a */
    public a f5708a;
    public final LogLevel b;
    public final String c;

    /* compiled from: Logger.kt */
    /* loaded from: classes6.dex */
    public interface a {
        boolean a(String str, String str2, Throwable th, Object... objArr);

        boolean b(String str, String str2, Throwable th, Object... objArr);

        boolean c(String str, String str2, Throwable th, Object... objArr);

        boolean d(String str, String str2, Throwable th, Object... objArr);

        boolean e(String str, String str2, Throwable th, Object... objArr);
    }

    public j0c() {
        this((LogLevel) null, 3);
    }

    public static /* synthetic */ void b(j0c j0c, String str, String str2, Throwable th, int i) {
        Object[] objArr = null;
        if ((i & 4) != 0) {
            th = null;
        }
        if ((i & 8) != 0) {
            objArr = new Object[0];
        }
        j0c.a(str, str2, th, objArr);
    }

    public static /* synthetic */ void d(j0c j0c, String str, String str2, Throwable th, int i) {
        Object[] objArr = null;
        if ((i & 4) != 0) {
            th = null;
        }
        if ((i & 8) != 0) {
            objArr = new Object[0];
        }
        j0c.c(str, str2, th, objArr);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x001b  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String e(java.lang.String r4, java.lang.Object... r5) {
        /*
            int r0 = r5.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r5, r0)
            if (r0 == 0) goto L_0x0018
            int r1 = r0.length
            if (r1 != 0) goto L_0x000b
            goto L_0x0018
        L_0x000b:
            int r1 = r0.length
            int r1 = r1 + -1
            r0 = r0[r1]
            boolean r1 = r0 instanceof java.lang.Throwable
            if (r1 != 0) goto L_0x0015
            goto L_0x0018
        L_0x0015:
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            goto L_0x0019
        L_0x0018:
            r0 = 0
        L_0x0019:
            if (r0 == 0) goto L_0x0027
            int r1 = r5.length
            int r1 = r1 + -1
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r1)
            java.lang.String r1 = "Arrays.copyOf(obj, obj.size - 1)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r1)
        L_0x0027:
            java.lang.String r1 = ""
            if (r5 == 0) goto L_0x004f
            int r2 = r5.length
            if (r2 == 0) goto L_0x004f
            if (r4 != 0) goto L_0x0031
            goto L_0x004f
        L_0x0031:
            kotlin.jvm.internal.StringCompanionObject r2 = kotlin.jvm.internal.StringCompanionObject.INSTANCE     // Catch: all -> 0x004e
            java.util.Locale r2 = java.util.Locale.US     // Catch: all -> 0x004e
            java.lang.String r3 = "Locale.US"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r3)     // Catch: all -> 0x004e
            int r3 = r5.length     // Catch: all -> 0x004e
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r3)     // Catch: all -> 0x004e
            int r3 = r5.length     // Catch: all -> 0x004e
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r3)     // Catch: all -> 0x004e
            java.lang.String r4 = java.lang.String.format(r2, r4, r5)     // Catch: all -> 0x004e
            java.lang.String r5 = "java.lang.String.format(locale, format, *args)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, r5)     // Catch: all -> 0x004e
            goto L_0x004f
        L_0x004e:
            r4 = r1
        L_0x004f:
            if (r4 != 0) goto L_0x0052
            goto L_0x0053
        L_0x0052:
            r1 = r4
        L_0x0053:
            if (r0 == 0) goto L_0x0066
            java.lang.String r4 = "  "
            java.lang.StringBuilder r4 = com.oplus.aiunit.vision.zm7.b(r1, r4)
            java.lang.String r5 = android.util.Log.getStackTraceString(r0)
            r4.append(r5)
            java.lang.String r1 = r4.toString()
        L_0x0066:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j0c.e(java.lang.String, java.lang.Object[]):java.lang.String");
    }

    public final void a(String str, String str2, Throwable th, Object... objArr) {
        Boolean bool;
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        if (this.b.compareTo(LogLevel.LEVEL_DEBUG) <= 0) {
            a aVar = this.f5708a;
            if (aVar != null) {
                bool = Boolean.valueOf(aVar.c(h(str), str2, th, Arrays.copyOf(objArr, objArr.length)));
            } else {
                bool = null;
            }
            if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
                Log.d(h(str), e(str2, Arrays.copyOf(objArr, objArr.length)), th);
            }
        }
    }

    public final void c(String str, String str2, Throwable th, Object... objArr) {
        Boolean bool;
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        if (this.b.compareTo(LogLevel.LEVEL_ERROR) <= 0) {
            a aVar = this.f5708a;
            if (aVar != null) {
                bool = Boolean.valueOf(aVar.b(h(str), str2, th, Arrays.copyOf(objArr, objArr.length)));
            } else {
                bool = null;
            }
            if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
                Log.e(h(str), e(str2, Arrays.copyOf(objArr, objArr.length)), th);
            }
        }
    }

    public final void f(String str, String str2, Throwable th, Object... objArr) {
        Boolean bool;
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        if (this.b.compareTo(LogLevel.LEVEL_INFO) <= 0) {
            a aVar = this.f5708a;
            if (aVar != null) {
                bool = Boolean.valueOf(aVar.a(h(str), str2, th, Arrays.copyOf(objArr, objArr.length)));
            } else {
                bool = null;
            }
            if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
                Log.i(h(str), e(str2, Arrays.copyOf(objArr, objArr.length)), th);
            }
        }
    }

    public final String h(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str2 = this.c;
        if (z) {
            return str2;
        }
        return mu4.b(str2, FilenameUtils.EXTENSION_SEPARATOR, str);
    }

    public final void i(String str, String str2, Throwable th, Object... objArr) {
        Boolean bool;
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        if (this.b.compareTo(LogLevel.LEVEL_VERBOSE) <= 0) {
            a aVar = this.f5708a;
            if (aVar != null) {
                bool = Boolean.valueOf(aVar.e(h(str), str2, th, Arrays.copyOf(objArr, objArr.length)));
            } else {
                bool = null;
            }
            if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
                Log.v(h(str), e(str2, Arrays.copyOf(objArr, objArr.length)), th);
            }
        }
    }

    public final void k(String str, String str2, Throwable th, Object... objArr) {
        Boolean bool;
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        if (this.b.compareTo(LogLevel.LEVEL_WARNING) <= 0) {
            a aVar = this.f5708a;
            if (aVar != null) {
                bool = Boolean.valueOf(aVar.d(h(str), str2, th, Arrays.copyOf(objArr, objArr.length)));
            } else {
                bool = null;
            }
            if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
                Log.w(h(str), e(str2, Arrays.copyOf(objArr, objArr.length)), th);
            }
        }
    }

    public /* synthetic */ j0c(LogLevel logLevel, int i) {
        this((i & 1) != 0 ? LogLevel.LEVEL_WARNING : logLevel, (i & 2) != 0 ? "TapHttp" : null);
    }

    public j0c(LogLevel logLevel, String str) {
        Intrinsics.checkParameterIsNotNull(logLevel, "logLevel");
        Intrinsics.checkParameterIsNotNull(str, "tagPrefix");
        this.b = logLevel;
        this.c = str;
    }
}
