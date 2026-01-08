package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Vibrator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VibratorUtils.kt */
/* loaded from: classes5.dex */
public final class lbn {

    /* renamed from: a  reason: collision with root package name */
    public static final lbn f6702a = new lbn();
    public static final String b = lbn.class.getSimpleName();

    public static void a(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            Object systemService = context.getSystemService("vibrator");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            ((Vibrator) systemService).vibrate(100);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            String str = b;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            c0c.b(str, "err = " + r3.getMessage());
        }
    }
}
