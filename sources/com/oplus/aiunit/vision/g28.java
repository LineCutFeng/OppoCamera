package com.oplus.aiunit.vision;

import com.oplus.framework.flags.Flags;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

/* compiled from: FlagsWrapper.kt */
/* loaded from: classes6.dex */
public final class g28 {
    @JvmStatic
    public static final boolean a() {
        Boolean bool;
        Lazy lazy = gbn.f4514a;
        if (!gbn.f(36, 36)) {
            return true;
        }
        try {
            Result.Companion companion = Result.Companion;
            bool = Result.m99constructorimpl(Boolean.valueOf(Flags.coloros1502ConfidentialZhuque()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(bool);
        if (r1 != null) {
            q8j.f("FlagsWrapper", "coloros1502ConfidentialZhuque, e:", r1);
        }
        Boolean bool2 = Boolean.TRUE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }
}
