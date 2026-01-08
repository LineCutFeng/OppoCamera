package com.oplus.aiunit.vision;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: ScopeDomain.kt */
/* loaded from: classes10.dex */
public final class kmn implements CoroutineScope {
    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return new CoroutineName("ViewModelScope").plus(tfj.b(Dispatchers.INSTANCE)).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(tfj.f10336a);
    }
}
