package com.oplus.aiunit.vision;

import com.oplus.wrapper.os.SystemProperties;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

/* compiled from: SystemPropertiesWrapper.kt */
/* loaded from: classes6.dex */
public final class cpl {
    @JvmStatic
    public static final String a(String str) {
        Object obj;
        String str2;
        try {
            Result.Companion companion = Result.Companion;
            if (gbn.f(-1, -1)) {
                str2 = SystemProperties.get(str);
            } else {
                str2 = bpl.a(str);
            }
            obj = Result.m99constructorimpl(str2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            q8j.f("SystemPropertiesWrapper", "get, e:", r0);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (String) obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final String b(String str, String str2) {
        String str3;
        String str4;
        try {
            Result.Companion companion = Result.Companion;
            if (gbn.f(-1, -1)) {
                str4 = SystemProperties.get(str, str2);
            } else {
                str4 = bpl.b(str, str2);
            }
            str3 = Result.m99constructorimpl(str4);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            str3 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(str3);
        if (r0 != null) {
            q8j.f("SystemPropertiesWrapper", "get, e:", r0);
        }
        if (!Result.m105isFailureimpl(str3)) {
            str2 = str3;
        }
        return str2;
    }

    @JvmStatic
    public static final boolean c(String str, boolean z) {
        Boolean bool;
        boolean z2;
        try {
            Result.Companion companion = Result.Companion;
            if (gbn.f(-1, -1)) {
                z2 = SystemProperties.getBoolean(str, z);
            } else {
                z2 = bpl.c(str, z);
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(bool);
        if (r0 != null) {
            q8j.f("SystemPropertiesWrapper", "getBoolean, e:", r0);
        }
        Boolean valueOf = Boolean.valueOf(z);
        if (Result.m105isFailureimpl(bool)) {
            bool = valueOf;
        }
        return ((Boolean) bool).booleanValue();
    }

    @JvmStatic
    public static final int d(String str, int i) {
        Integer num;
        int i2;
        try {
            Result.Companion companion = Result.Companion;
            if (gbn.f(-1, -1)) {
                i2 = SystemProperties.getInt(str, i);
            } else {
                i2 = bpl.d(str, i);
            }
            num = Result.m99constructorimpl(Integer.valueOf(i2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(num);
        if (r0 != null) {
            q8j.f("SystemPropertiesWrapper", "getInt, e:", r0);
        }
        Integer valueOf = Integer.valueOf(i);
        if (Result.m105isFailureimpl(num)) {
            num = valueOf;
        }
        return ((Number) num).intValue();
    }

    @JvmStatic
    public static final long e(String str, long j) {
        Long l;
        long j2;
        try {
            Result.Companion companion = Result.Companion;
            if (gbn.f(-1, -1)) {
                j2 = SystemProperties.getLong(str, j);
            } else {
                j2 = bpl.e(str, j);
            }
            l = Result.m99constructorimpl(Long.valueOf(j2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            l = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(l);
        if (r0 != null) {
            q8j.f("SystemPropertiesWrapper", "getLong, e:", r0);
        }
        Long valueOf = Long.valueOf(j);
        if (Result.m105isFailureimpl(l)) {
            l = valueOf;
        }
        return ((Number) l).longValue();
    }
}
