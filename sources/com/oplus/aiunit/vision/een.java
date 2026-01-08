package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class een extends Lambda implements Function2<oi9, Function0<? extends Unit>, Unit> {
    public static final een INSTANCE = new een();

    public een() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(oi9 oi9, Function0<? extends Unit> function0) {
        invoke(oi9, (Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    public final void invoke(oi9 oi9, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(oi9, "frameBuffer");
        Intrinsics.checkNotNullParameter(function0, "consumedReply");
        function0.invoke();
    }
}
