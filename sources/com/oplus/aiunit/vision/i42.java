package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import com.oplus.wrapper.graphics.BitmapFactory;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;

/* compiled from: BitmapFactoryWrapper.kt */
/* loaded from: classes6.dex */
public final class i42 {
    @JvmStatic
    public static final void a(BitmapFactory.Options options) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.a()) {
                new BitmapFactory.Options(options).setInPostProc(true);
            } else {
                h42.a(options);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f("BitmapFactoryWrapper", "setInPostProc, failed! e=", r2);
        }
    }
}
