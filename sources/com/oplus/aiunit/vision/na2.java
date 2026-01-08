package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class na2 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isSupportOcrScanner;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public na2(boolean z) {
        super(0);
        this.$isSupportOcrScanner = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onPhotoToPdfClick, support OcrScanner is " + this.$isSupportOcrScanner;
    }
}
