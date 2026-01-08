package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConciseContainerSection.kt */
/* loaded from: classes8.dex */
public final class ndf extends Lambda implements Function0<String> {
    final /* synthetic */ float $displayCornerRadius;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ndf(float f) {
        super(0);
        this.$displayCornerRadius = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryInitViewOutlineRadius] displayCornerRadius=" + this.$displayCornerRadius;
    }
}
