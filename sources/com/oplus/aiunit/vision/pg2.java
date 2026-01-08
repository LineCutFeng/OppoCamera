package com.oplus.aiunit.vision;

import android.os.Build;
import com.oplus.os.OplusBuild;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BuildWrapper.kt */
@SourceDebugExtension({"SMAP\nBuildWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuildWrapper.kt\ncom/oplus/gallery/addon/os/BuildWrapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1#2:104\n*E\n"})
/* loaded from: classes6.dex */
public final class pg2 {
    @JvmStatic
    public static final int a() {
        Integer num;
        int i;
        try {
            Result.Companion companion = Result.Companion;
            if (e()) {
                i = OplusBuild.VERSION.SDK_VERSION;
            } else {
                i = OplusBuild.getOplusOSVERSION();
            }
            num = Result.m99constructorimpl(Integer.valueOf(i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(num);
        if (r1 != null) {
            q8j.f("BuildWrapper", "getOplusOSVERSION, e:", r1);
        }
        if (Result.m105isFailureimpl(num)) {
            num = 0;
        }
        return ((Number) num).intValue();
    }

    @JvmStatic
    public static final String b() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(OplusBuild.VERSION.RELEASE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            q8j.f("BuildWrapper", "getOplusReleaseVersion, e:", r1);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (String) obj;
    }

    @JvmStatic
    public static final int c() {
        Integer num;
        try {
            Result.Companion companion = Result.Companion;
            num = Result.m99constructorimpl(Integer.valueOf(OplusBuild.VERSION.SDK_VERSION));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(num);
        if (r1 != null) {
            q8j.f("BuildWrapper", "getOplusSdkVersion, e:", r1);
        }
        if (Result.m105isFailureimpl(num)) {
            num = -1;
        }
        return ((Number) num).intValue();
    }

    @JvmStatic
    public static final int d() {
        Integer num;
        try {
            Result.Companion companion = Result.Companion;
            num = Result.m99constructorimpl(Integer.valueOf(OplusBuild.VERSION.SDK_SUB_VERSION));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(num);
        if (r1 != null) {
            q8j.f("BuildWrapper", "getOplusSubSdkVersion, e:", r1);
        }
        if (Result.m105isFailureimpl(num)) {
            num = -1;
        }
        return ((Number) num).intValue();
    }

    @JvmStatic
    public static final boolean e() {
        Object obj;
        boolean z;
        try {
            Result.Companion companion = Result.Companion;
            if (Build.VERSION.SDK_INT >= 34) {
                z = true;
            } else {
                z = false;
            }
            obj = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            q8j.f("BuildWrapper", "isAtLeastAndroidU, e:", r1);
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }
}
