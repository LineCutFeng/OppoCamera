package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelPermissionManager.kt */
/* loaded from: classes10.dex */
public final class o0n extends Lambda implements Function0<String> {
    final /* synthetic */ int $requestCode;
    final /* synthetic */ int $resultCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o0n(int i, int i2) {
        super(0);
        this.$requestCode = i;
        this.$resultCode = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onActivityResult. requestCode: " + this.$requestCode + ", resultCode: " + this.$resultCode;
    }
}
