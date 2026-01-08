package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vvg;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class dwg extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isSlotRotated;
    final /* synthetic */ vvg.e $loadingStage;
    final /* synthetic */ Ref.BooleanRef $shouldDelayResetRotation;
    final /* synthetic */ Ref.BooleanRef $shouldResetRotation;
    final /* synthetic */ t7l $this_resetSlotRotationIfNeeded;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dwg(t7l t7l, vvg.e eVar, boolean z, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2) {
        super(0);
        this.$this_resetSlotRotationIfNeeded = t7l;
        this.$loadingStage = eVar;
        this.$isSlotRotated = z;
        this.$shouldResetRotation = booleanRef;
        this.$shouldDelayResetRotation = booleanRef2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[resetSlotRotationIfNeeded] slot=" + this.$this_resetSlotRotationIfNeeded.f10242a.b + ", loadingStage=" + this.$loadingStage + ", isSlotRotated=" + this.$isSlotRotated + ", shouldResetRotation=" + this.$shouldResetRotation.element + ", shouldDelayResetRotation=" + this.$shouldDelayResetRotation.element;
    }
}
