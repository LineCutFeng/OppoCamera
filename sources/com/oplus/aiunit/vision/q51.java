package com.oplus.aiunit.vision;

import android.app.Application;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ApplicationFactory.kt */
/* loaded from: classes10.dex */
public final class q51 implements gaa {

    /* renamed from: a  reason: collision with root package name */
    public final Application f8812a;

    public q51(Application application) {
        Intrinsics.checkNotNullParameter(application, "app");
        this.f8812a = application;
    }

    @Override // com.oplus.aiunit.vision.gaa
    public final <T> T create(Class<T> cls) {
        T t;
        Intrinsics.checkNotNullParameter(cls, "clazz");
        try {
            Result.Companion companion = Result.Companion;
            t = (T) Result.m99constructorimpl(cls.getConstructor(Application.class).newInstance(this.f8812a));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            t = (T) Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(t);
        if (r5 != null) {
            kg8.o("ApplicationFactory", "create: ", r5);
        }
        if (Result.m105isFailureimpl(t)) {
            return null;
        }
        return t;
    }
}
