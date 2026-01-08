package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.viewmodel.popout.PopoutResultState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class fe4 extends Lambda implements Function0<String> {
    final /* synthetic */ PopoutResultState $error;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fe4(PopoutResultState popoutResultState) {
        super(0);
        this.$error = popoutResultState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[dealPopoutError] error = " + this.$error;
    }
}
