package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OneTouchShareViewModel.kt */
/* loaded from: classes10.dex */
public final class fce extends Lambda implements Function0<String> {
    final /* synthetic */ jce this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fce(jce jce) {
        super(0);
        this.this$0 = jce;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[enableOneTouchShare] setOrUpdateSharePaths : selectedItems = " + this.this$0.f5837a.getSelectedItems().size() + ' ';
    }
}
