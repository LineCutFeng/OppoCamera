package com.oplus.aiunit.vision;

import android.view.SurfaceControl;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EdrEffectUtils.kt */
@SourceDebugExtension({"SMAP\nEdrEffectUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EdrEffectUtils.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/EdrEffectUtils$setUHdrInfo$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,255:1\n31#2,6:256\n*S KotlinDebug\n*F\n+ 1 EdrEffectUtils.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/EdrEffectUtils$setUHdrInfo$1\n*L\n147#1:256,6\n*E\n"})
/* loaded from: classes9.dex */
public final class tx6 extends Lambda implements Function0<Unit> {
    final /* synthetic */ px6 $edrApplyMode;
    final /* synthetic */ int $index;
    final /* synthetic */ Ref.BooleanRef $result;
    final /* synthetic */ SurfaceControl $surfaceControl;
    final /* synthetic */ SurfaceControl.Transaction $transaction;
    final /* synthetic */ UltraHdrInfo $ultraHdrInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tx6(Ref.BooleanRef booleanRef, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, UltraHdrInfo ultraHdrInfo, int i, px6 px6) {
        super(0);
        this.$result = booleanRef;
        this.$surfaceControl = surfaceControl;
        this.$transaction = transaction;
        this.$ultraHdrInfo = ultraHdrInfo;
        this.$index = i;
        this.$edrApplyMode = px6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Object obj;
        Ref.BooleanRef booleanRef = this.$result;
        SurfaceControl surfaceControl = this.$surfaceControl;
        SurfaceControl.Transaction transaction = this.$transaction;
        UltraHdrInfo ultraHdrInfo = this.$ultraHdrInfo;
        int i = this.$index;
        px6 px6 = this.$edrApplyMode;
        long nanoTime = System.nanoTime();
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(ultraHdrInfo, "info");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        try {
            Result.Companion companion = Result.Companion;
            Class<?> cls = Class.forName("com.oplus.view.OplusEdrUtils");
            Intrinsics.checkNotNull(cls);
            Object invoke = cls.getMethod("setEdrGainmapInfo", SurfaceControl.class, SurfaceControl.Transaction.class, Class.forName("com.oplus.view.OplusEdrUtils$OplusSkGainmapInfo"), Integer.TYPE).invoke(cls, surfaceControl, transaction, vx6.k(ultraHdrInfo), Integer.valueOf(i));
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.Boolean");
            obj = Result.m99constructorimpl(Boolean.valueOf(((Boolean) invoke).booleanValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            q8j.f("EdrUtilsWrapper", "setEdrUHDRInfo failed with exception", r4);
            r4.printStackTrace();
        }
        obj = Boolean.FALSE;
        if (Result.m105isFailureimpl(obj)) {
        }
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            vx6.a(px6, transaction, null);
        }
        booleanRef.element = bool.booleanValue();
        int i2 = this.$index;
        SurfaceControl surfaceControl2 = this.$surfaceControl;
        Ref.BooleanRef booleanRef2 = this.$result;
        StringBuilder a2 = be8.a("setUHdrInfo index ", i2, ", layer:");
        a2.append(surfaceControl2.hashCode());
        a2.append(", success:");
        a2.append(booleanRef2.element);
        a2.append(" cost ");
        a2.append(System.nanoTime() - nanoTime);
        zr2.e(a2, " ns", "EdrEffectUtils", null);
    }
}
