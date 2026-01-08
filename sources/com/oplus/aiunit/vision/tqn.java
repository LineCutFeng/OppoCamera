package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkEditingVM.kt */
/* loaded from: classes10.dex */
public final class tqn extends Lambda implements Function0<String> {
    final /* synthetic */ jsn $watermarkInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tqn(jsn jsn) {
        super(0);
        this.$watermarkInfo = jsn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[operateHasselWatermark] hasHasselbladWatermark=" + this.$watermarkInfo.g();
    }
}
