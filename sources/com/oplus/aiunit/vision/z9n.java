package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.Process;
import com.oplus.aiunit.vision.y9n;
import com.oplus.osense.OsenseResClient;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UxThreadUtils.kt */
/* loaded from: classes6.dex */
public final class z9n {
    @JvmStatic
    public static final boolean a(y9n.a aVar) {
        boolean z;
        int i = aVar.c;
        if (i == -1 || csd.a() >= i) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            q8j.e("UxThreadUtils", "checkSupportedOsVersion, is not support");
        }
        return z;
    }

    @JvmStatic
    public static final void b(y9n.a aVar) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(aVar, "uxThreadScene");
        if (a(aVar)) {
            int a2 = aVar.a();
            q8j.e("UxThreadUtils", "release, eventId: " + a2);
            try {
                Result.Companion companion = Result.Companion;
                OsenseResClient osenseResClient = OsenseResClient.get(z9n.class);
                if (osenseResClient != null) {
                    osenseResClient.releaseSysResource(a2);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                obj = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                q8j.f("UxThreadUtils", "release, fail: " + r3, null);
            }
        }
    }

    @JvmStatic
    public static final void c(y9n.a aVar, int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(aVar, "uxThreadScene");
        if (a(aVar)) {
            String b = aVar.b();
            int a2 = aVar.a();
            q8j.e("UxThreadUtils", "reportKeyThread, threadName: " + b + ", eventId: " + a2);
            try {
                Result.Companion companion = Result.Companion;
                OsenseResClient osenseResClient = OsenseResClient.get(z9n.class);
                Unit unit = null;
                if (osenseResClient != null) {
                    osenseResClient.reportKeyThread(b, i, a2, (Bundle) null);
                    unit = Unit.INSTANCE;
                }
                obj = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                q8j.f("UxThreadUtils", "reportKeyThread failed, " + r4, null);
            }
        }
    }

    @JvmStatic
    public static final void d(y9n.a aVar) {
        Object obj;
        Intrinsics.checkNotNullParameter(aVar, "uxThreadScene");
        if (a(aVar)) {
            int a2 = aVar.a();
            q8j.e("UxThreadUtils", "requestSysResource, eventId: " + a2);
            try {
                Result.Companion companion = Result.Companion;
                OsenseResClient osenseResClient = OsenseResClient.get(z9n.class);
                Unit unit = null;
                if (osenseResClient != null) {
                    osenseResClient.requestSysResource(a2, (Bundle) null);
                    unit = Unit.INSTANCE;
                }
                obj = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                q8j.f("UxThreadUtils", "requestSysResource failed, " + r3, null);
            }
        }
    }

    @JvmStatic
    public static final void e(y9n.a aVar, Function0 function0) {
        Intrinsics.checkNotNullParameter(aVar, "uxThreadScene");
        Intrinsics.checkNotNullParameter(function0, "block");
        if (!a(aVar)) {
            function0.invoke();
            return;
        }
        String str = aVar.b;
        String name = Thread.currentThread().getName();
        try {
            Thread.currentThread().setName(str);
            c(aVar, Process.myTid());
            d(aVar);
            function0.invoke();
        } finally {
            b(aVar);
            Thread.currentThread().setName(name);
        }
    }
}
