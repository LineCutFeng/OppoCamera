package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTextureFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class min extends Lambda implements Function0<String> {
    final /* synthetic */ int $dstDataSpace;
    final /* synthetic */ int $srcDataspace;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public min(int i, int i2) {
        super(0);
        this.$srcDataspace = i;
        this.$dstDataSpace = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cfi.a("[::compactDataSpace] compact dataSpace from ", this.$srcDataspace, " to ", this.$dstDataSpace);
    }
}
