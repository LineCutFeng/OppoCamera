package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriverUtil.kt */
/* loaded from: classes9.dex */
public final class y98 extends Lambda implements Function0<String> {
    final /* synthetic */ String $inSourceSemantic;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y98(String str) {
        super(0);
        this.$inSourceSemantic = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("[prepareInputResource], prepare inSourceSemantic = "), this.$inSourceSemantic, " is fail.");
    }
}
