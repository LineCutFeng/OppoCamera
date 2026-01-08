package com.oplus.aiunit.vision;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: ScopeDomain.kt */
/* loaded from: classes10.dex */
public final class h3d implements CoroutineScope {
    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return new CoroutineName("ModelScope").plus(Dispatchers.getIO()).plus(tfj.f10336a).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    }
}
