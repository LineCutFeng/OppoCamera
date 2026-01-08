package com.oplus.aiunit.vision;

import android.app.OplusActivityManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

/* compiled from: ActivityManagerWrapper.kt */
/* loaded from: classes6.dex */
public final class ut {
    @JvmStatic
    public static final boolean a(int i) {
        Boolean bool;
        try {
            Result.Companion companion = Result.Companion;
            bool = Result.m99constructorimpl(Boolean.valueOf(new OplusActivityManager().requestDeviceFolded(i, false)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(bool);
        if (r0 != null) {
            q8j.f("ActivityManagerWrapper", "requestDeviceFolded, e:", r0);
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }
}
