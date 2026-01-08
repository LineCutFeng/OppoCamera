package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuToPdfActionRule.kt */
/* loaded from: classes8.dex */
public final class afg extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isSupportOcrScanner;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public afg(boolean z) {
        super(0);
        this.$isSupportOcrScanner = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[execute] support OcrScanner is " + this.$isSupportOcrScanner;
    }
}
