package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.nearx.track.internal.common.TrackEnv;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackExt.kt */
/* loaded from: classes11.dex */
public final class tmm {

    /* renamed from: a  reason: collision with root package name */
    public static i0c f10424a = new i0c(false);

    public static final void a(Function0<Unit> function0) {
        Intrinsics.checkParameterIsNotNull(function0, "runnable");
        h79.j.execute(new smm(function0));
    }

    public static final String b(Throwable th) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(th, "$this$stackMsg");
        if (h79.g == TrackEnv.TEST) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return "";
        }
        String stackTraceString = Log.getStackTraceString(th);
        Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(this)");
        return stackTraceString;
    }
}
