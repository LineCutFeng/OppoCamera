package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SaveOliveFileTask.kt */
/* loaded from: classes11.dex */
public final class acj extends Lambda implements Function0<String> {
    final /* synthetic */ HdrTransformData $hdrTransformData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public acj(HdrTransformData hdrTransformData) {
        super(0);
        this.$hdrTransformData = hdrTransformData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[writeHdrTransformDataIfNeed] hdrTransformData=" + this.$hdrTransformData;
    }
}
