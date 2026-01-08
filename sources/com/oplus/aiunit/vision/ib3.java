package com.oplus.aiunit.vision;

import android.view.Choreographer;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChoreographerWrapper.kt */
/* loaded from: classes6.dex */
public final class ib3 {
    @JvmStatic
    public static final long a(Choreographer choreographer) {
        Long l;
        Intrinsics.checkNotNullParameter(choreographer, TypedValues.AttributesType.S_TARGET);
        try {
            Result.Companion companion = Result.Companion;
            l = Result.m99constructorimpl(Long.valueOf(com.oplus.wrapper.view.Choreographer.getVsyncId(choreographer)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            l = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m105isFailureimpl(l)) {
            l = -1L;
        }
        return ((Number) l).longValue();
    }
}
