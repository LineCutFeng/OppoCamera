package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class g1j extends Lambda implements Function0<String> {
    final /* synthetic */ szi $typeButton;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g1j(szi szi) {
        super(0);
        this.$typeButton = szi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clearRedundantTypeButtonData, typeButtonId:" + this.$typeButton.f10156a;
    }
}
