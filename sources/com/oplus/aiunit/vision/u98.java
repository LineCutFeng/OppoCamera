package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriverUtil.kt */
/* loaded from: classes9.dex */
public final class u98 extends Lambda implements Function0<String> {
    final /* synthetic */ String $hdrInfoKey;
    final /* synthetic */ BaseFrame $sourceFrame;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u98(BaseFrame baseFrame, String str) {
        super(0);
        this.$sourceFrame = baseFrame;
        this.$hdrInfoKey = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[prepareAdditionalData], convert hdrFrameType = " + this.$sourceFrame.o() + " error, hdrInfoKey = " + this.$hdrInfoKey;
    }
}
