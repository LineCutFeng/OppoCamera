package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SessionProxy.kt */
/* loaded from: classes10.dex */
public final class l0k extends Lambda implements Function0<String> {
    final /* synthetic */ yde $newRecord;
    final /* synthetic */ yde $oldRecord;
    final /* synthetic */ boolean $render;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l0k(boolean z, yde yde, yde yde2) {
        super(0);
        this.$render = z;
        this.$oldRecord = yde;
        this.$newRecord = yde2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "modifyEffect: render = " + this.$render + " oldRecord = " + this.$oldRecord + " , newRecord = " + this.$newRecord;
    }
}
