package com.oplus.aiunit.vision;

import android.util.Log;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LogcatChannel.kt */
/* loaded from: classes9.dex */
public final class e0c {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3497a = true;

    public final void a(String str, Throwable th, Function0<String> function0) {
        String invoke;
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        if (this.f3497a && (invoke = function0.invoke()) != null) {
            if (th != null) {
                invoke = invoke.concat(ael.b(th));
                Intrinsics.checkNotNull(invoke);
            }
            Log.d(str, invoke);
        }
    }

    public final void b(String str, Throwable th, Function0<String> function0) {
        String invoke;
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        if (this.f3497a && (invoke = function0.invoke()) != null) {
            if (th != null) {
                invoke = invoke.concat(ael.b(th));
                Intrinsics.checkNotNull(invoke);
            }
            Log.e(str, invoke);
        }
    }

    public final void c(String str, Throwable th, Function0<String> function0) {
        String invoke;
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        if (this.f3497a && (invoke = function0.invoke()) != null) {
            if (th != null) {
                invoke = invoke.concat(ael.b(th));
                Intrinsics.checkNotNull(invoke);
            }
            Log.i(str, invoke);
        }
    }

    public final void d(String str, Throwable th, Function0<String> function0) {
        String invoke;
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        if (this.f3497a && (invoke = function0.invoke()) != null) {
            if (th != null) {
                invoke = invoke.concat(ael.b(th));
                Intrinsics.checkNotNull(invoke);
            }
            Log.v(str, invoke);
        }
    }

    public final void e(String str, Throwable th, Function0<String> function0) {
        String invoke;
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        if (this.f3497a && (invoke = function0.invoke()) != null) {
            if (th != null) {
                invoke = invoke.concat(ael.b(th));
                Intrinsics.checkNotNull(invoke);
            }
            Log.w(str, invoke);
        }
    }
}
