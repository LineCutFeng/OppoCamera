package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoMenuExecutor.kt */
/* loaded from: classes8.dex */
public final class g9g<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k9g f4481a;

    public g9g(k9g k9g) {
        this.f4481a = k9g;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        qi8.c(e9g.INSTANCE, new f9g((jj5) obj, this.f4481a));
        return Unit.INSTANCE;
    }
}
