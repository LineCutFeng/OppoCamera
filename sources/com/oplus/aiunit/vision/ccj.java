package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SaveOliveFileTask.kt */
/* loaded from: classes11.dex */
public final class ccj extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $commitResult;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ccj(boolean z) {
        super(0);
        this.$commitResult = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[writeHdrTransformDataIfNeed] write result=" + this.$commitResult;
    }
}
