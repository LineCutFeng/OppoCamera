package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriverUtil.kt */
/* loaded from: classes9.dex */
public final class h98 extends Lambda implements Function0<String> {
    final /* synthetic */ String $sourceType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h98(String str) {
        super(0);
        this.$sourceType = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[allocateOutputSource] The sourceType is not support yet, sourceType=" + this.$sourceType;
    }
}
