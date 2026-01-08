package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PreviewMaskContract.kt */
/* loaded from: classes9.dex */
public final class buh<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ xth f2529a;

    public buh(xth xth) {
        this.f2529a = xth;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        jj5 jj5 = (jj5) obj;
        qi8.c(zth.INSTANCE, new auh(this.f2529a));
        return Unit.INSTANCE;
    }
}
