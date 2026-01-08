package com.oplus.aiunit.vision;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: IGroupPhotoScope.kt */
/* loaded from: classes9.dex */
public final class yd9 implements CoroutineScope {

    /* renamed from: a  reason: collision with root package name */
    public final CoroutineContext f12509a = new CoroutineName("GroupPhotoScope").plus(tfj.b(Dispatchers.INSTANCE)).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(tfj.f10336a);

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f12509a;
    }
}
