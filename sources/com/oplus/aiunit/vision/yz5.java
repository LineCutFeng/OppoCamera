package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vz5;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DynamicPriorityRateLimiter.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class yz5 extends FunctionReferenceImpl implements Function1<Runnable, Unit> {
    public yz5(Object obj) {
        super(1, obj, vz5.c.class, TrackHelper.KEY_CANCEL, "cancel(Ljava/lang/Runnable;)V", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Runnable runnable) {
        invoke(runnable);
        return Unit.INSTANCE;
    }

    public final void invoke(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "p0");
        ((vz5.c) this.receiver).a(runnable);
    }
}
