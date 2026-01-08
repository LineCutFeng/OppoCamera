package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssembler.kt */
/* loaded from: classes9.dex */
public final class d78 extends Lambda implements Function0<String> {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ int $currentCacheEffectIndex;
    final /* synthetic */ int $textureId;
    final /* synthetic */ n68 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d78(n68 n68, int i, String str, int i2) {
        super(0);
        this.this$0 = n68;
        this.$textureId = i;
        this.$cacheKey = str;
        this.$currentCacheEffectIndex = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getInputFrameFromCache], sessionName = " + this.this$0.b.f8285a + ", hitting GPU cache:true!!, textureId = " + this.$textureId + ", cacheKey = " + this.$cacheKey + ", currentCacheEffectIndex = " + this.$currentCacheEffectIndex;
    }
}
