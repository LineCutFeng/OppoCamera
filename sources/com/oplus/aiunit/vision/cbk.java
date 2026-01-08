package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class cbk extends Lambda implements Function0<String> {
    final /* synthetic */ int $breakpointWindowHeight;
    final /* synthetic */ int $windowHeight;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cbk(int i, int i2) {
        super(0);
        this.$windowHeight = i;
        this.$breakpointWindowHeight = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "refreshGalleryHeight, wHeight=" + this.$windowHeight + ", breakpoint=" + this.$breakpointWindowHeight;
    }
}
