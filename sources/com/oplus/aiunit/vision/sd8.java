package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* compiled from: CoroutineScopeExt.kt */
/* loaded from: classes9.dex */
public final class sd8<T> implements qd8<T> {

    /* renamed from: a  reason: collision with root package name */
    public final mcb f9854a;
    public final T b;
    public final boolean c;

    public sd8(mcb mcb, T t, boolean z) {
        Intrinsics.checkNotNullParameter(mcb, "jobWrapper");
        this.f9854a = mcb;
        this.b = t;
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.qd8
    public final Job b() {
        mcb mcb = this.f9854a;
        synchronized (mcb.f7118a) {
            if (mcb.b == null) {
                Result.Companion companion = Result.Companion;
                mcb.f7118a.wait(100);
                Throwable r1 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                if (r1 != null) {
                    kg8.l("CoroutineScopeExt", 3, "job get : ", r1);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        return mcb.b;
    }

    @Override // com.oplus.aiunit.vision.qd8
    public final T get() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.qd8, com.oplus.aiunit.vision.r0m.c
    public final boolean isCancelled() {
        return this.c;
    }
}
