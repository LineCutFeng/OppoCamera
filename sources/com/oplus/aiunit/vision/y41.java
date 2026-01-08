package com.oplus.aiunit.vision;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: ScopeDomain.kt */
/* loaded from: classes10.dex */
public final class y41 implements CoroutineScope {

    /* renamed from: a  reason: collision with root package name */
    public static final y41 f12395a = new y41();

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return new CoroutineName("AppScope").plus(tfj.b(Dispatchers.INSTANCE)).plus(tfj.f10336a).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    }
}
