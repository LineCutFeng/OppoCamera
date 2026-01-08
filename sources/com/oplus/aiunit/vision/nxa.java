package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageResizeUtil.kt */
/* loaded from: classes9.dex */
public final class nxa extends Lambda implements Function0<String> {
    final /* synthetic */ int $longPhotoMemoryLimit;
    final /* synthetic */ int $occupyBytes;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nxa(int i, int i2) {
        super(0);
        this.$occupyBytes = i;
        this.$longPhotoMemoryLimit = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getLimitLength occupyBytes:" + this.$occupyBytes + ", longPhotoMemoryLimit:" + this.$longPhotoMemoryLimit;
    }
}
