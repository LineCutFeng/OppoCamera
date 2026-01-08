package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mga;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsOperationTaskDispatcher.kt */
/* loaded from: classes9.dex */
public abstract class eo<T extends mga> implements oga<T> {

    /* renamed from: a  reason: collision with root package name */
    public final oga<T> f3777a;

    public eo(ige ige) {
        Intrinsics.checkNotNullParameter(ige, "taskManager");
        this.f3777a = ige;
    }

    @Override // com.oplus.aiunit.vision.oga
    public final T c() {
        return this.f3777a.c();
    }

    @Override // com.oplus.aiunit.vision.oga
    public final void d(int i, oc0 oc0) {
        this.f3777a.d(i, oc0);
    }

    @Override // com.oplus.aiunit.vision.oga
    public final boolean e() {
        return this.f3777a.e();
    }

    @Override // com.oplus.aiunit.vision.oga
    public final void f() {
        this.f3777a.f();
    }
}
