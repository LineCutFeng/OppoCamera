package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.tfj;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: ScopeDomain.kt */
/* loaded from: classes10.dex */
public final class tvi implements CoroutineScope {

    /* renamed from: a  reason: collision with root package name */
    public static final tvi f10550a = new tvi();

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        CoroutineName coroutineName = new CoroutineName("RescanScope");
        Dispatchers dispatchers = Dispatchers.INSTANCE;
        tfj.p pVar = tfj.f10336a;
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        return coroutineName.plus((ExecutorCoroutineDispatcher) tfj.i.getValue()).plus(tfj.f10336a).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    }
}
