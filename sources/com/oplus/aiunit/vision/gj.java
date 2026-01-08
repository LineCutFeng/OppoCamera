package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import com.oplus.wrapper.os.Trace;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ATrace.kt */
/* loaded from: classes8.dex */
public final class gj {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f4600a = LazyKt.lazy(b.INSTANCE);
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: ATrace.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                Trace.traceCounter(2, "isGraphicsTraceCounterSupported", 1);
                obj = Result.m99constructorimpl(Boolean.TRUE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            obj = Boolean.FALSE;
            if (Result.m105isFailureimpl(obj)) {
            }
            return (Boolean) obj;
        }
    }

    /* compiled from: ATrace.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                Trace.traceBegin(2, "isGraphicsTraceSupported");
                Trace.traceEnd(2);
                obj = Result.m99constructorimpl(Boolean.TRUE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            obj = Boolean.FALSE;
            if (Result.m105isFailureimpl(obj)) {
            }
            return (Boolean) obj;
        }
    }

    @SuppressLint({"UnclosedTrace"})
    public static final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        if (((Boolean) f4600a.getValue()).booleanValue()) {
            Trace.traceBegin(2, str);
        } else {
            android.os.Trace.beginSection(str);
        }
    }

    public static final void b(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        if (((Boolean) b.getValue()).booleanValue()) {
            Trace.traceCounter(2, str, i);
        } else {
            android.os.Trace.setCounter(str, (long) i);
        }
    }

    public static final void c() {
        if (((Boolean) f4600a.getValue()).booleanValue()) {
            Trace.traceEnd(2);
        } else {
            android.os.Trace.endSection();
        }
    }
}
