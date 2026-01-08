package com.oplus.aiunit.vision;

import androidx.hardware.SyncFenceCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class ren extends Lambda implements Function4<xj9, oi9, si9, Function0<? extends Unit>, Unit> {
    final /* synthetic */ Function2<oi9, Function0<Unit>, Unit> $onPostProcessAction;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.oi9, ? super kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ren(Function2<? super oi9, ? super Function0<Unit>, Unit> function2) {
        super(4);
        this.$onPostProcessAction = function2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(xj9 xj9, oi9 oi9, si9 si9, Function0<? extends Unit> function0) {
        invoke(xj9, oi9, si9, (Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    public final void invoke(xj9 xj9, oi9 oi9, si9 si9, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(oi9, "frameBuffer");
        Intrinsics.checkNotNullParameter(si9, "frameDesc");
        Intrinsics.checkNotNullParameter(function0, "consumedReply");
        SyncFenceCompat c = si9.c();
        if (c != null) {
            c.awaitForever();
        }
        SyncFenceCompat c2 = si9.c();
        if (c2 != null) {
            c2.close();
        }
        this.$onPostProcessAction.invoke(oi9, function0);
    }
}
