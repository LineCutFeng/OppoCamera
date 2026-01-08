package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrVideoOliveSelfTransformGLProcessor.kt */
/* loaded from: classes8.dex */
public final class bu9 extends Lambda implements Function0<String> {
    final /* synthetic */ HdrTransformData $data;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bu9(HdrTransformData hdrTransformData) {
        super(0);
        this.$data = hdrTransformData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<getValidCcmData>, ccmData is null, version=" + this.$data.getVersion() + ",  use default ccmData.";
    }
}
