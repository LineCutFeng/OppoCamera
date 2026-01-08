package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class q88 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $needRecycleOther;
    final /* synthetic */ int $requestCode;
    final /* synthetic */ int $textureId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q88(int i, int i2, boolean z) {
        super(0);
        this.$requestCode = i;
        this.$textureId = i2;
        this.$needRecycleOther = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[recycleTexture] requestCode:" + this.$requestCode + ", textureId = " + this.$textureId + ", needRecycleOther = " + this.$needRecycleOther;
    }
}
