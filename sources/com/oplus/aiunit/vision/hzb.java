package com.oplus.aiunit.vision;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LockExt.kt */
/* loaded from: classes9.dex */
public final class hzb {
    public static final void a(ReentrantLock reentrantLock, Function0<Unit> function0) {
        Object obj;
        Intrinsics.checkNotNullParameter(reentrantLock, "<this>");
        Intrinsics.checkNotNullParameter(function0, "block");
        try {
            Result.Companion companion = Result.Companion;
            reentrantLock.lock();
            function0.invoke();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            v83.f("lock exception: ", r5, "LockExt", 5, null);
        }
        reentrantLock.unlock();
    }
}
