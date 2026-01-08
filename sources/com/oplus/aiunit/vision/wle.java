package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OtherSystemStorage.kt */
/* loaded from: classes9.dex */
public final class wle extends Lambda implements Function0<Boolean> {
    final /* synthetic */ boolean $isAndesSearchEnabled;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wle(boolean z) {
        super(0);
        this.$isAndesSearchEnabled = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(this.$isAndesSearchEnabled);
    }
}
