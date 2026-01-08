package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vvg;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class cwg extends Lambda implements Function0<String> {
    final /* synthetic */ vvg.e $loadingStage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cwg(vvg.e eVar) {
        super(0);
        this.$loadingStage = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[resetSlotRotationIfNeeded] unknown loadingStage=" + this.$loadingStage + ", forget handling it?";
    }
}
