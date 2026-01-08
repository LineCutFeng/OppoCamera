package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vz5;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DynamicPriorityRateLimiter.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class b06 extends FunctionReferenceImpl implements Function1<vz5.b, Unit> {
    public b06(Object obj) {
        super(1, obj, vz5.class, "onTaskDone", "onTaskDone(Lcom/oplus/gallery/business/ratelimiter/DynamicPriorityRateLimiter$ITaskReply;)V", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(vz5.b bVar) {
        invoke(bVar);
        return Unit.INSTANCE;
    }

    public final void invoke(vz5.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "p0");
        vz5 vz5 = (vz5) this.receiver;
        AtomicLong atomicLong = vz5.i;
        synchronized (vz5) {
            vz5.f.decrementAndGet();
            vz5.h.removeIf(new azj(new a06(bVar), 1));
            vz5.c();
        }
    }
}
