package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class n2g extends Lambda implements Function0<String> {
    final /* synthetic */ int $height;
    final /* synthetic */ int $width;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n2g(int i, int i2) {
        super(0);
        this.$width = i;
        this.$height = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[translateToLocation] imageBoundingBoxOnScreen width=" + this.$width + " height=" + this.$height;
    }
}
