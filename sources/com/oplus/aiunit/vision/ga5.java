package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultFactory.kt */
/* loaded from: classes10.dex */
public final class ga5 implements gaa {

    /* renamed from: a  reason: collision with root package name */
    public static final ga5 f4494a = new ga5();

    @Override // com.oplus.aiunit.vision.gaa
    public final <T> T create(Class<T> cls) {
        T t;
        Intrinsics.checkNotNullParameter(cls, "clazz");
        try {
            Result.Companion companion = Result.Companion;
            t = (T) Result.m99constructorimpl(cls.newInstance());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            t = (T) Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(t);
        if (r3 != null) {
            kg8.o("DefaultFactory", "create: ", r3);
        }
        if (Result.m105isFailureimpl(t)) {
            return null;
        }
        return t;
    }
}
