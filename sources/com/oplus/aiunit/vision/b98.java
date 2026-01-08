package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class b98 extends Lambda implements Function0<String> {
    final /* synthetic */ int $requestCode;
    final /* synthetic */ int $textureId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b98(int i, int i2) {
        super(0);
        this.$requestCode = i;
        this.$textureId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[recycleTexture], consumed requestCode = " + this.$requestCode + ", textureId = " + this.$textureId;
    }
}
