package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class itm extends Lambda implements Function0<String> {
    final /* synthetic */ ry4 $cropAction;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public itm(ry4 ry4) {
        super(0);
        this.$cropAction = ry4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[CropRsp] cmz.debug, val: " + this.$cropAction;
    }
}
