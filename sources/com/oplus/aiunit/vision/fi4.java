package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class fi4 extends Lambda implements Function0<String> {
    final /* synthetic */ tii $previewArea;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fi4(tii tii) {
        super(0);
        this.$previewArea = tii;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyPreviewArea] previewArea: " + this.$previewArea;
    }
}
