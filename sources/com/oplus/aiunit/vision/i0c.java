package com.oplus.aiunit.vision;

import android.util.Log;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.log.Logger;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: Logger.kt */
/* loaded from: classes11.dex */
public final class i0c {
    public static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(i0c.class), "cacheProcessFlag", "getCacheProcessFlag()Ljava/lang/String;"))};

    /* renamed from: a */
    public final boolean f5306a;
    public final Lazy b;
    public zca c;

    /* compiled from: Logger.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[");
            h5i.d.getClass();
            sb.append(h5i.a());
            sb.append(']');
            return sb.toString();
        }
    }

    public i0c() {
        this(false);
    }

    public static /* synthetic */ void b(i0c i0c, String str, String str2, Throwable th, int i) {
        Object[] objArr = null;
        if ((i & 4) != 0) {
            th = null;
        }
        if ((i & 8) != 0) {
            objArr = new Object[0];
        }
        i0c.a(str, str2, th, objArr);
    }

    public static /* synthetic */ void d(i0c i0c, String str, String str2, Throwable th, int i) {
        Object[] objArr = null;
        if ((i & 4) != 0) {
            th = null;
        }
        if ((i & 8) != 0) {
            objArr = new Object[0];
        }
        i0c.c(str, str2, th, objArr);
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
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.i0c.e(java.lang.String, java.lang.Object[]):java.lang.String");
    }

    public static /* synthetic */ void h(i0c i0c, String str, String str2, Throwable th, int i) {
        Object[] objArr = null;
        if ((i & 4) != 0) {
            th = null;
        }
        if ((i & 8) != 0) {
            objArr = new Object[0];
        }
        i0c.g(str, str2, th, objArr);
    }

    public static void i(i0c i0c, String str, String str2) {
        String str3;
        Boolean bool;
        Logger logger;
        boolean z = false;
        Object[] objArr = new Object[0];
        i0c.getClass();
        Intrinsics.checkParameterIsNotNull(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkParameterIsNotNull(str2, "format");
        Intrinsics.checkParameterIsNotNull(objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        if (i0c.f5306a) {
            if (str.length() == 0) {
                z = true;
            }
            if (z) {
                str3 = "Track.Core" + i0c.f();
            } else {
                StringBuilder b = hbd.b("Track.Core.", str);
                b.append(i0c.f());
                str3 = b.toString();
            }
            zca zca = i0c.c;
            if (zca != null) {
                zca.d(str3, str2, Arrays.copyOf(objArr, objArr.length));
                bool = Boolean.FALSE;
            } else {
                bool = null;
            }
            if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
                Log.d(str3, e(str2, Arrays.copyOf(objArr, objArr.length)), null);
            }
            tm9 a2 = tm9.a();
            String e = e(str2, Arrays.copyOf(objArr, objArr.length));
            if (!tm9.e) {
                a2.getClass();
            } else if (a2.c && (logger = a2.f10417a) != null) {
                logger.getSimpleLog().d(str3, e);
            }
        }
    }

    public static /* synthetic */ void m(i0c i0c, String str, String str2, Throwable th, int i) {
        Object[] objArr = null;
        if ((i & 4) != 0) {
            th = null;
        }
        if ((i & 8) != 0) {
            objArr = new Object[0];
        }
        i0c.l(str, str2, th, objArr);
    }

    public final void a(String str, String str2, Throwable th, Object... objArr) {
        Boolean bool;
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        if (this.f5306a) {
            zca zca = this.c;
            if (zca != null) {
                zca.d(j(str), str2, Arrays.copyOf(objArr, objArr.length));
                bool = Boolean.FALSE;
            } else {
                bool = null;
            }
            if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
                Log.d(j(str), e(str2, Arrays.copyOf(objArr, objArr.length)), th);
            }
        }
    }

    public final void c(String str, String str2, Throwable th, Object... objArr) {
        Boolean bool;
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        if (this.f5306a) {
            zca zca = this.c;
            if (zca != null) {
                zca.e(j(str), str2, Arrays.copyOf(objArr, objArr.length));
                bool = Boolean.FALSE;
            } else {
                bool = null;
            }
            if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
                Log.e(j(str), e(str2, Arrays.copyOf(objArr, objArr.length)), th);
            }
        }
    }

    public final String f() {
        boolean z = h79.f4943a;
        if (!h79.f4943a) {
            return "";
        }
        h5i.d.getClass();
        if (h5i.c()) {
            return "";
        }
        KProperty kProperty = d[0];
        return (String) this.b.getValue();
    }

    public final void g(String str, String str2, Throwable th, Object... objArr) {
        Boolean bool;
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        if (this.f5306a) {
            zca zca = this.c;
            if (zca != null) {
                zca.i(j(str), str2, Arrays.copyOf(objArr, objArr.length));
                bool = Boolean.FALSE;
            } else {
                bool = null;
            }
            if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
                Log.i(j(str), e(str2, Arrays.copyOf(objArr, objArr.length)), th);
            }
        }
    }

    public final String j(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "Track" + f();
        }
        StringBuilder b = hbd.b("Track.", str);
        b.append(f());
        return b.toString();
    }

    public final void k(String str, String str2, Throwable th, Object... objArr) {
        Boolean bool;
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        if (this.f5306a) {
            zca zca = this.c;
            if (zca != null) {
                zca.v(j(str), str2, Arrays.copyOf(objArr, objArr.length));
                bool = Boolean.FALSE;
            } else {
                bool = null;
            }
            if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
                Log.v(j(str), e(str2, Arrays.copyOf(objArr, objArr.length)), th);
            }
        }
    }

    public final void l(String str, String str2, Throwable th, Object... objArr) {
        Boolean bool;
        sd5.b(str, TriggerEvent.NOTIFICATION_TAG, str2, "format", objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        if (this.f5306a) {
            zca zca = this.c;
            if (zca != null) {
                zca.w(j(str), str2, Arrays.copyOf(objArr, objArr.length));
                bool = Boolean.FALSE;
            } else {
                bool = null;
            }
            if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
                Log.w(j(str), e(str2, Arrays.copyOf(objArr, objArr.length)), th);
            }
        }
    }

    public i0c(boolean z) {
        this.f5306a = z || dpl.c("persist.sys.assert.panic");
        this.b = LazyKt.lazy(a.INSTANCE);
        this.c = e8k.f3584a;
    }
}
