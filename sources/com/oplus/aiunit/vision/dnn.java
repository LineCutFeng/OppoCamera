package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewWrapper.kt */
/* loaded from: classes6.dex */
public final class dnn {
    @JvmStatic
    public static final boolean a(View view) {
        Boolean bool;
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(26, 1)) {
                z = new com.oplus.wrapper.view.View(view).isVisibleToUser();
            } else {
                z = lmn.a(view);
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(bool);
        if (r0 != null) {
            q8j.f("ViewWrapper", "isVisibleToUser, e:", r0);
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }
}
