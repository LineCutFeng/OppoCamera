package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ConfigAbilityWrapper.kt */
@SourceDebugExtension({"SMAP\nConfigAbilityWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigAbilityWrapper.kt\ncom/oplus/gallery/basebiz/helper/ConfigAbilityWrapper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,208:1\n81#2:209\n81#2:210\n81#2:211\n81#2:212\n81#2:213\n81#2:214\n81#2:215\n81#2:216\n81#2:217\n81#2:218\n81#2:219\n*S KotlinDebug\n*F\n+ 1 ConfigAbilityWrapper.kt\ncom/oplus/gallery/basebiz/helper/ConfigAbilityWrapper\n*L\n40#1:209\n59#1:210\n77#1:211\n95#1:212\n113#1:213\n131#1:214\n155#1:215\n166#1:216\n177#1:217\n188#1:218\n199#1:219\n*E\n"})
/* loaded from: classes8.dex */
public final class bq4 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    @JvmStatic
    @JvmOverloads
    public static final boolean a(String str) {
        GalleryApplication galleryApplication;
        h7a h7a;
        Intrinsics.checkNotNullParameter(str, "configId");
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        if (context instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) context;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            h7a = (h7a) galleryApplication.a(h7a.class);
        } else {
            h7a = th;
        }
        if (h7a != null) {
            try {
                return h7a.contains(str);
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(h7a, th);
                }
            }
        } else {
            kg8.o("ConfigAbilityWrapper", "contains configAbility is null, configId:".concat(str), th);
            return false;
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "configId");
        return e(str, false, 6);
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean c(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "configId");
        return e(str, z, 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    @JvmStatic
    @JvmOverloads
    public static final boolean d(String str, boolean z, boolean z2) {
        GalleryApplication galleryApplication;
        h7a h7a;
        Intrinsics.checkNotNullParameter(str, "configId");
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        if (context instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) context;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            h7a = (h7a) galleryApplication.a(h7a.class);
        } else {
            h7a = th;
        }
        if (h7a != null) {
            try {
                Boolean l6 = h7a.l6(str, z);
                if (l6 != null) {
                    z = l6.booleanValue();
                }
                return z;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(h7a, th);
                }
            }
        } else {
            kg8.o("ConfigAbilityWrapper", "getBoolean configAbility is null, configId:" + str, th);
            return z2;
        }
    }

    public static /* synthetic */ boolean e(String str, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        return d(str, z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    @JvmStatic
    @JvmOverloads
    public static final int f(String str, int i) {
        GalleryApplication galleryApplication;
        h7a h7a;
        Intrinsics.checkNotNullParameter(str, "configId");
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        if (context instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) context;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            h7a = (h7a) galleryApplication.a(h7a.class);
        } else {
            h7a = th;
        }
        if (h7a != null) {
            try {
                Integer d4 = h7a.d4(i, str);
                if (d4 != null) {
                    return d4.intValue();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(h7a, th);
                }
            }
        }
        kg8.o("ConfigAbilityWrapper", "getInt configAbility is null, configId:" + str, th);
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    @JvmStatic
    @JvmOverloads
    public static final long g(String str, long j) {
        GalleryApplication galleryApplication;
        h7a h7a;
        Intrinsics.checkNotNullParameter(str, "configId");
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        if (context instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) context;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            h7a = (h7a) galleryApplication.a(h7a.class);
        } else {
            h7a = th;
        }
        if (h7a != null) {
            try {
                Long n7 = h7a.n7(j, str);
                if (n7 != null) {
                    return n7.longValue();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(h7a, th);
                }
            }
        }
        kg8.o("ConfigAbilityWrapper", "getLong configAbility is null, configId:" + str, th);
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object h(java.lang.String r3) {
        /*
            java.lang.String r0 = "configId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
            r1 = 0
            if (r0 == 0) goto L_0x000b
            goto L_0x0011
        L_0x000b:
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        L_0x0011:
            boolean r2 = r0 instanceof com.oplus.gallery.framework.app.GalleryApplication
            if (r2 == 0) goto L_0x0018
            com.oplus.gallery.framework.app.GalleryApplication r0 = (com.oplus.gallery.framework.app.GalleryApplication) r0
            goto L_0x0019
        L_0x0018:
            r0 = r1
        L_0x0019:
            if (r0 == 0) goto L_0x0024
            java.lang.Class<com.oplus.aiunit.vision.h7a> r2 = com.oplus.aiunit.vision.h7a.class
            java.lang.AutoCloseable r0 = r0.a(r2)
            com.oplus.aiunit.vision.h7a r0 = (com.oplus.aiunit.vision.h7a) r0
            goto L_0x0025
        L_0x0024:
            r0 = r1
        L_0x0025:
            if (r0 == 0) goto L_0x003a
            java.lang.Object r2 = r0.u0(r1, r3)     // Catch: all -> 0x0033
            kotlin.jdk7.AutoCloseableKt.closeFinally(r0, r1)
            if (r2 != 0) goto L_0x0031
            goto L_0x003a
        L_0x0031:
            r1 = r2
            goto L_0x0045
        L_0x0033:
            r3 = move-exception
            throw r3     // Catch: all -> 0x0035
        L_0x0035:
            r1 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r0, r3)
            throw r1
        L_0x003a:
            java.lang.String r0 = "getObject configAbility is null, configId:"
            java.lang.String r3 = r0.concat(r3)
            java.lang.String r0 = "ConfigAbilityWrapper"
            com.oplus.aiunit.vision.kg8.o(r0, r3, r1)
        L_0x0045:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bq4.h(java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    @JvmStatic
    @JvmOverloads
    public static final String i(String str, String str2) {
        GalleryApplication galleryApplication;
        h7a h7a;
        Intrinsics.checkNotNullParameter(str, "configId");
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        if (context instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) context;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            h7a = (h7a) galleryApplication.a(h7a.class);
        } else {
            h7a = th;
        }
        if (h7a != null) {
            try {
                String R6 = h7a.R6(str, str2);
                if (R6 != null) {
                    return R6;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(h7a, th);
                }
            }
        }
        kg8.o("ConfigAbilityWrapper", "getString configAbility is null, configId:" + str, th);
        return str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    @JvmStatic
    @JvmOverloads
    public static final void j(String str, l7a l7a) {
        GalleryApplication galleryApplication;
        h7a h7a;
        Intrinsics.checkNotNullParameter(str, "configId");
        Intrinsics.checkNotNullParameter(l7a, "listener");
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        if (context instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) context;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            h7a = (h7a) galleryApplication.a(h7a.class);
        } else {
            h7a = th;
        }
        if (h7a != null) {
            try {
                h7a.Y7(str, l7a);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(h7a, th);
                }
            }
        } else {
            kg8.o("ConfigAbilityWrapper", "registerListener configAbility is null, configId:".concat(str), th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    @JvmStatic
    @JvmOverloads
    public static final void k(String str, l7a l7a) {
        GalleryApplication galleryApplication;
        h7a h7a;
        Intrinsics.checkNotNullParameter(str, "configId");
        Intrinsics.checkNotNullParameter(l7a, "listener");
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        if (context instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) context;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            h7a = (h7a) galleryApplication.a(h7a.class);
        } else {
            h7a = th;
        }
        if (h7a != null) {
            try {
                h7a.i8(str, l7a);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(h7a, th);
                }
            }
        } else {
            kg8.o("ConfigAbilityWrapper", "unregisterListener configAbility is null, configId:".concat(str), th);
        }
    }

    @JvmStatic
    public static final int l() {
        Integer num;
        try {
            Result.Companion companion = Result.Companion;
            num = Result.m99constructorimpl(100);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(num);
        if (r2 != null) {
            q8j.f("ZoomWindowManagerWrapper", "windowingModeZoom, e:", r2);
        }
        if (Result.m105isFailureimpl(num)) {
            num = 100;
        }
        return ((Number) num).intValue();
    }
}
