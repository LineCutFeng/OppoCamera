package com.oplus.aiunit.vision;

import com.oplus.wrapper.os.Trace;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;

/* compiled from: TraceWrapper.kt */
/* loaded from: classes6.dex */
public final class blm {
    @JvmStatic
    public static final void a(String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(26, 1)) {
                Trace.traceBegin(2, str);
            } else {
                ukm.a(str);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f("TraceWrapper", "traceBegin, e:", r2);
        }
    }

    @JvmStatic
    public static final void b() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(26, 1)) {
                Trace.traceEnd(2);
            } else {
                ukm.b();
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            q8j.f("TraceWrapper", "traceEnd, e:", r0);
        }
    }
}
