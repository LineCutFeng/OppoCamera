package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewMaskContract.kt */
/* loaded from: classes9.dex */
public final class fuh extends Lambda implements Function0<String> {
    final /* synthetic */ xth this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fuh(xth xth) {
        super(0);
        this.this$0 = xth;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shouldDisappearPreviewMask]:isFocusContentRenderingReady: " + this.this$0.l() + " , isPhotoPageScrolling: " + this.this$0.m() + " , isThumbLineScrolling: " + this.this$0.o();
    }
}
