package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class pvn extends Lambda implements Function0<String> {
    final /* synthetic */ String $styleId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pvn(String str) {
        super(0);
        this.$styleId = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "MasterStyleDebug:[onStyleSelected], styleId:" + this.$styleId;
    }
}
