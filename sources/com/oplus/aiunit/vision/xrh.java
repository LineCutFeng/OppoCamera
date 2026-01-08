package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationSystem.kt */
/* loaded from: classes8.dex */
public final class xrh extends Lambda implements Function0<String> {
    final /* synthetic */ tii $previewArea;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xrh(tii tii) {
        super(0);
        this.$previewArea = tii;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        tii tii = this.$previewArea;
        return "[redrawPreviewIfNeeded] redraw, previewArea=" + tii;
    }
}
