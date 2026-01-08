package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BeautyVM.kt */
/* loaded from: classes10.dex */
public final class y02 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $hasModified;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y02(boolean z) {
        super(0);
        this.$hasModified = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "notifyConfirm: hasModified = " + this.$hasModified;
    }
}
