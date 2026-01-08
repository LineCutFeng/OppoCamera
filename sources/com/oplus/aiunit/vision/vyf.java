package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class vyf extends Lambda implements Function0<String> {
    final /* synthetic */ mrb $lnsMenuState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vyf(mrb mrb) {
        super(0);
        this.$lnsMenuState = mrb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onShareActionStateChanged] share fail, current state: " + this.$lnsMenuState;
    }
}
