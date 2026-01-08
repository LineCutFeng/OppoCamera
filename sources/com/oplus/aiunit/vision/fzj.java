package com.oplus.aiunit.vision;

import android.os.IBinder;
import com.oplus.wrapper.os.ServiceManager;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

/* compiled from: ServiceManagerWrapper.kt */
/* loaded from: classes6.dex */
public final class fzj {
    @JvmStatic
    public static final IBinder a(String str) {
        Object obj;
        IBinder iBinder;
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(26, 1)) {
                iBinder = ServiceManager.checkService(str);
            } else {
                iBinder = ezj.a(str);
            }
            obj = Result.m99constructorimpl(iBinder);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            q8j.f("ServiceManagerWrapper", "checkService, e:", r0);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (IBinder) obj;
    }
}
