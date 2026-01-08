package com.oplus.aiunit.vision;

import android.view.SurfaceControl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EdrEffectUtils.kt */
@SourceDebugExtension({"SMAP\nEdrEffectUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EdrEffectUtils.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/EdrEffectUtils$setMetaData$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,255:1\n31#2,6:256\n*S KotlinDebug\n*F\n+ 1 EdrEffectUtils.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/EdrEffectUtils$setMetaData$1\n*L\n120#1:256,6\n*E\n"})
/* loaded from: classes9.dex */
public final class sx6 extends Lambda implements Function0<Unit> {
    final /* synthetic */ px6 $edrApplyMode;
    final /* synthetic */ int $index;
    final /* synthetic */ byte[] $metadata;
    final /* synthetic */ Ref.BooleanRef $result;
    final /* synthetic */ SurfaceControl $surfaceControl;
    final /* synthetic */ SurfaceControl.Transaction $transaction;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sx6(Ref.BooleanRef booleanRef, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, byte[] bArr, int i, px6 px6) {
        super(0);
        this.$result = booleanRef;
        this.$surfaceControl = surfaceControl;
        this.$transaction = transaction;
        this.$metadata = bArr;
        this.$index = i;
        this.$edrApplyMode = px6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Ref.BooleanRef booleanRef = this.$result;
        SurfaceControl surfaceControl = this.$surfaceControl;
        SurfaceControl.Transaction transaction = this.$transaction;
        byte[] bArr = this.$metadata;
        int i = this.$index;
        px6 px6 = this.$edrApplyMode;
        long nanoTime = System.nanoTime();
        booleanRef.element = vx6.i(surfaceControl, transaction, bArr, i, px6);
        int i2 = this.$index;
        SurfaceControl surfaceControl2 = this.$surfaceControl;
        Ref.BooleanRef booleanRef2 = this.$result;
        StringBuilder a2 = be8.a("setMetaData index ", i2, ", layer:");
        a2.append(surfaceControl2.hashCode());
        a2.append(", success:");
        a2.append(booleanRef2.element);
        a2.append(" cost ");
        a2.append(System.nanoTime() - nanoTime);
        zr2.e(a2, " ns", "EdrEffectUtils", null);
    }
}
