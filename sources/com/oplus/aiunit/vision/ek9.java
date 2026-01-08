package com.oplus.aiunit.vision;

import androidx.hardware.SyncFenceCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxSurfaceCtrlFboRenderer.kt */
/* loaded from: classes8.dex */
public final class ek9 extends Lambda implements Function1<SyncFenceCompat, Unit> {
    final /* synthetic */ oi9 $buffer;
    final /* synthetic */ ri9 $frameBufferPool;
    final /* synthetic */ kj9 $frameDesc;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ek9(kj9 kj9, ri9 ri9, oi9 oi9) {
        super(1);
        this.$frameDesc = kj9;
        this.$frameBufferPool = ri9;
        this.$buffer = oi9;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SyncFenceCompat syncFenceCompat) {
        invoke(syncFenceCompat);
        return Unit.INSTANCE;
    }

    public final void invoke(SyncFenceCompat syncFenceCompat) {
        Intrinsics.checkNotNullParameter(syncFenceCompat, "releaseFence");
        SyncFenceCompat syncFenceCompat2 = this.$frameDesc.b;
        if (syncFenceCompat2 != null) {
            syncFenceCompat2.close();
        }
        kj9 kj9 = this.$frameDesc;
        kj9.b = syncFenceCompat;
        this.$frameBufferPool.j3(this.$buffer, kj9);
    }
}
