package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class r04 extends Lambda implements Function0<String> {
    final /* synthetic */ long $fileSize;
    final /* synthetic */ Size $resolution;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r04(Size size, long j) {
        super(0);
        this.$resolution = size;
        this.$fileSize = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Size size = this.$resolution;
        long j = this.$fileSize;
        return "[estimatedImageFileSize] resolution:" + size + ", fileSize:" + j;
    }
}
