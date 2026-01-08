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

/* compiled from: EditingCoroutineScope.kt */
/* loaded from: classes9.dex */
public final class v86 implements CoroutineScope {

    /* renamed from: a  reason: collision with root package name */
    public final CoroutineContext f11133a;

    public v86() {
        CoroutineName coroutineName = new CoroutineName("EditingCoroutineScope");
        Dispatchers dispatchers = Dispatchers.INSTANCE;
        tfj.p pVar = tfj.f10336a;
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        this.f11133a = coroutineName.plus((ExecutorCoroutineDispatcher) tfj.m.getValue()).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(tfj.f10336a);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f11133a;
    }
}
