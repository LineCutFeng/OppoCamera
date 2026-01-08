package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ColorModelManager.kt */
/* loaded from: classes9.dex */
public final class pk4 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $value;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pk4(boolean z) {
        super(0);
        this.$value = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isWideColorGamutV2Open]: " + this.$value;
    }
}
