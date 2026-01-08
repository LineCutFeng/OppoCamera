package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: FramePipelineAssembler.kt */
/* loaded from: classes9.dex */
public final class e78 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<BaseFrame> $cacheFrame;
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ int $currentCacheEffectIndex;
    final /* synthetic */ n68 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e78(n68 n68, Ref.ObjectRef<BaseFrame> objectRef, String str, int i) {
        super(0);
        this.this$0 = n68;
        this.$cacheFrame = objectRef;
        this.$cacheKey = str;
        this.$currentCacheEffectIndex = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getInputFrameFromCache], sessionName = " + this.this$0.b.f8285a + ", hitting CPU cache:true!!, cacheFrame = " + this.$cacheFrame.element + ", cacheKey = " + this.$cacheKey + ", currentCacheEffectIndex = " + this.$currentCacheEffectIndex;
    }
}
