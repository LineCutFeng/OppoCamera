package com.oplus.aiunit.vision;

import com.oplus.wrapper.os.UserHandle;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

/* compiled from: UserHandleWrapper.kt */
/* loaded from: classes6.dex */
public final class a9n {
    @JvmStatic
    public static final Integer a() {
        Object obj;
        int i;
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(27, 11)) {
                i = UserHandle.myUserId();
            } else {
                i = z8n.a();
            }
            obj = Result.m99constructorimpl(Integer.valueOf(i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            q8j.f("UserHandleWrapper", "myUserId, e:", r1);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (Integer) obj;
    }
}
