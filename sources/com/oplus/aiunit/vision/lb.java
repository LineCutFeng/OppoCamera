package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.re8;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: IAIEliminateScope.kt */
/* loaded from: classes10.dex */
public final class lb implements CoroutineScope, g9a {

    /* renamed from: a  reason: collision with root package name */
    public final g9a f6689a;
    public final CoroutineContext b = new CoroutineName("IAIEliminateScope").plus(tfj.b(Dispatchers.INSTANCE)).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(tfj.f10336a);

    public lb(g9a g9a) {
        Intrinsics.checkNotNullParameter(g9a, "glScope");
        this.f6689a = g9a;
    }

    @Override // com.oplus.aiunit.vision.g9a
    public final <T> na1.a<T> g(re8.a<T> aVar, na1.c<T> cVar) {
        Intrinsics.checkNotNullParameter(aVar, "job");
        return this.f6689a.g(aVar, cVar);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b;
    }
}
