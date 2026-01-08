package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FuncUtilsKt {
    public static final <R> Object runCatchingExceptCancellation(Function0<? extends R> function0) {
        Intrinsics.checkNotNullParameter(function0, "block");
        try {
            Result.Companion companion = Result.Companion;
            return Result.m99constructorimpl(function0.invoke());
        } catch (InterruptedException e) {
            throw e;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.m99constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final <R> Object runCatchingOnlyCancellation(Function0<? extends R> function0) {
        Intrinsics.checkNotNullParameter(function0, "block");
        try {
            Result.Companion companion = Result.Companion;
            return Result.m99constructorimpl(function0.invoke());
        } catch (CancellationException e) {
            Result.Companion companion2 = Result.Companion;
            return Result.m99constructorimpl(ResultKt.createFailure(e));
        }
    }
}
