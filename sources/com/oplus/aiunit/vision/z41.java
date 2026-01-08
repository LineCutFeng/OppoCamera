package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ufj;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: ScopeDomain.kt */
/* loaded from: classes7.dex */
public final class z41 implements CoroutineScope {

    /* renamed from: a  reason: collision with root package name */
    public static final z41 f12836a = new z41();

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        CoroutineName coroutineName = new CoroutineName("AppScope");
        Dispatchers dispatchers = Dispatchers.INSTANCE;
        ufj.c cVar = ufj.f10794a;
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        return coroutineName.plus((CoroutineDispatcher) ufj.c.getValue()).plus(ufj.f10794a).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    }
}
