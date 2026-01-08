package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class tyf extends Lambda implements Function0<String> {
    final /* synthetic */ mrb $lnsMenuState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tyf(mrb mrb) {
        super(0);
        this.$lnsMenuState = mrb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onSaveActionStateChanged] save fail, current state: " + this.$lnsMenuState;
    }
}
