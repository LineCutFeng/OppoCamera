package com.oplus.aiunit.vision;

import android.util.Size;
import android.view.AttachedSurfaceControl;
import android.view.SurfaceControl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EdrEffectUtils.kt */
@SourceDebugExtension({"SMAP\nEdrEffectUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EdrEffectUtils.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/EdrEffectUtils$setContentSize$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,255:1\n31#2,6:256\n*S KotlinDebug\n*F\n+ 1 EdrEffectUtils.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/EdrEffectUtils$setContentSize$1\n*L\n178#1:256,6\n*E\n"})
/* loaded from: classes9.dex */
public final class qx6 extends Lambda implements Function0<Unit> {
    final /* synthetic */ AttachedSurfaceControl $attachedSurfaceControl;
    final /* synthetic */ Size $contentSize;
    final /* synthetic */ px6 $edrApplyMode;
    final /* synthetic */ int $index;
    final /* synthetic */ Ref.BooleanRef $result;
    final /* synthetic */ SurfaceControl $surfaceControl;
    final /* synthetic */ SurfaceControl.Transaction $transaction;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qx6(Ref.BooleanRef booleanRef, SurfaceControl surfaceControl, AttachedSurfaceControl attachedSurfaceControl, SurfaceControl.Transaction transaction, Size size, int i, px6 px6) {
        super(0);
        this.$result = booleanRef;
        this.$surfaceControl = surfaceControl;
        this.$attachedSurfaceControl = attachedSurfaceControl;
        this.$transaction = transaction;
        this.$contentSize = size;
        this.$index = i;
        this.$edrApplyMode = px6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Ref.BooleanRef booleanRef = this.$result;
        SurfaceControl surfaceControl = this.$surfaceControl;
        AttachedSurfaceControl attachedSurfaceControl = this.$attachedSurfaceControl;
        SurfaceControl.Transaction transaction = this.$transaction;
        Size size = this.$contentSize;
        int i = this.$index;
        px6 px6 = this.$edrApplyMode;
        long nanoTime = System.nanoTime();
        booleanRef.element = vx6.e(surfaceControl, attachedSurfaceControl, transaction, size, i, px6);
        int i2 = this.$index;
        SurfaceControl surfaceControl2 = this.$surfaceControl;
        Size size2 = this.$contentSize;
        Ref.BooleanRef booleanRef2 = this.$result;
        StringBuilder a2 = be8.a("setContentSize index ", i2, ", layer:");
        a2.append(surfaceControl2.hashCode());
        a2.append(" contentSize:");
        a2.append(size2);
        a2.append(" success:");
        a2.append(booleanRef2.element);
        a2.append(" cost ");
        a2.append(System.nanoTime() - nanoTime);
        zr2.e(a2, " ns", "EdrEffectUtils", null);
    }
}
