package com.oplus.aiunit.vision;

import android.os.PowerManager;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

/* compiled from: PowerManagerWrapper.kt */
/* loaded from: classes6.dex */
public final class tkh {
    @JvmStatic
    public static final int a(PowerManager powerManager) {
        Integer num;
        int i;
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(26, 1)) {
                i = new com.oplus.wrapper.os.PowerManager(powerManager).getMaximumScreenBrightnessSetting();
            } else {
                i = rkh.a(powerManager);
            }
            num = Result.m99constructorimpl(Integer.valueOf(i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(num);
        if (r0 != null) {
            q8j.f("PowerManagerWrapper", "getMaximumScreenBrightnessSetting, e:", r0);
        }
        if (Result.m105isFailureimpl(num)) {
            num = 255;
        }
        return ((Number) num).intValue();
    }
}
